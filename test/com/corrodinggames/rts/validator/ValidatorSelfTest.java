package com.corrodinggames.rts.validator;

import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import javax.imageio.ImageIO;

/**
 * Self-contained pure-JDK end-to-end test suite for RwModValidator and Main CLI.
 */
public class ValidatorSelfTest {
    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) throws Exception {
        File coreAssetsDir = args.length > 0 ? new File(args[0]) : null;
        File tempRoot = Files.createTempDirectory("rwmod_validator_suite_").toFile();
        try {
            byte[] validPng = createPng(32, 32);

            if (coreAssetsDir != null && coreAssetsDir.isDirectory()) {
                File megaBuilders = new File(coreAssetsDir, "builtin_mods/mega_builders");
                if (megaBuilders.isDirectory()) {
                    testRealMegaBuilders(coreAssetsDir, megaBuilders);
                }
            }

            testValidRwmodArchive(coreAssetsDir, tempRoot, validPng);
            testValidZipArchiveStrictWorkshop(tempRoot, validPng);
            testMinVersionTooHigh(tempRoot, validPng);
            testDirectoryNamedRwmod(tempRoot);
            testCorruptArchive(tempRoot);
            testNestedModInfoHint(tempRoot);
            testMissingModInfoStrictWorkshop(tempRoot, validPng);
            testMissingThumbnail(tempRoot);
            testCorruptThumbnail(tempRoot);
            testUnusedIniKey(tempRoot, validPng);
            testInvalidLogicBoolean(tempRoot, validPng);
            testMissingOrCorruptUnitImage(tempRoot);
            testPathTraversalInCopyFrom(tempRoot, validPng);
            testBrokenCrossUnitRef(tempRoot, validPng);
            testStrictLevelTagSpace(tempRoot, validPng);
            testInvalidEffectStripIndex(tempRoot, validPng);
            testMissingMusicOggs(tempRoot, validPng);
            testDuplicateHiddenActionKey(tempRoot, validPng);
            testCliExitCodesAndJson(tempRoot, validPng);

            System.out.println();
            System.out.println("========================================");
            System.out.println("Test Summary: " + passed + " passed, " + failed + " failed");
            System.out.println("========================================");
            if (failed > 0) {
                System.exit(1);
            }
        } finally {
            deleteRecursively(tempRoot);
        }
    }

    private static void testRealMegaBuilders(File coreAssetsDir, File megaBuilders) {
        ValidationOptions opts = new ValidationOptions().setCoreAssetsDir(coreAssetsDir);
        ValidationReport rep = RwModValidator.validate(megaBuilders, opts);
        assertTrue("real_mega_builders.valid", rep.isValid(), rep.toHumanString(true));
        assertTrue("real_mega_builders.coreUnits", rep.coreUnitCount >= 100, "coreUnits=" + rep.coreUnitCount);
        assertTrue("real_mega_builders.modUnits", rep.modUnitCount >= 1, "modUnits=" + rep.modUnitCount);
    }

    private static void testValidRwmodArchive(File coreAssetsDir, File root, byte[] png) throws Exception {
        File rwmod = new File(root, "valid_mod.rwmod");
        try (ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(rwmod))) {
            putText(zos, "mod-info.txt",
                "[mod]\n" +
                "title: Test Valid Mod\n" +
                "description: Line1\\nLine2\n" +
                "minVersion: 1.15\n" +
                "thumbnail: thumb.png\n" +
                "[music]\n" +
                "sourceFolder: music\n");
            putBytes(zos, "thumb.png", png);
            putText(zos, "music/theme.ogg", "OggS-dummy-placeholder");
            putText(zos, "all-units.template",
                "[core]\n" +
                "@global BASE_HP: 250\n" +
                "tags: mod_tag\n");
            putText(zos, "units/scout.ini",
                "[core]\n" +
                "@define LOCAL_ARMOUR: 5\n" +
                "name: custom_valid_scout\n" +
                "price: 100\n" +
                "maxHp: ${BASE_HP}\n" +
                "armour: ${LOCAL_ARMOUR}\n" +
                "mass: 1000\n" +
                "radius: 11\n" +
                "@memory counter: number\n" +
                (coreAssetsDir != null ? "builtFrom_1_name: landFactory\nbuiltFrom_1_pos: 5\n" : "") +
                "[graphics]\n" +
                "image: ../body.png\n" +
                "[attack]\n" +
                "canAttack: false\n" +
                "[movement]\n" +
                "movementType: LAND\n" +
                "moveSpeed: 1.2\n" +
                "[effect_boom]\n" +
                "stripIndex: shockwave\n" +
                "life: 30\n" +
                "[action_ping]\n" +
                "text: Ping\n" +
                "isVisible: if self.hp(greaterThan=10) and self.tags(includes='mod_tag')\n" +
                "@copyFromSection: template_hidden_tpl\n" +
                "[template_hidden_tpl]\n" +
                "price: 0\n");
            putBytes(zos, "body.png", png);
        }

        ValidationOptions opts = new ValidationOptions()
            .setCoreAssetsDir(coreAssetsDir)
            .setStrictWorkshop(true);
        ValidationReport rep = RwModValidator.validate(rwmod, opts);
        assertTrue("valid_rwmod.valid", rep.isValid(), rep.toHumanString(true));
        assertTrue("valid_rwmod.type", "RWMOD_ARCHIVE".equals(rep.packageType), rep.packageType);
        assertTrue("valid_rwmod.modUnitCount", rep.modUnitCount == 1, "count=" + rep.modUnitCount);
        assertTrue("valid_rwmod.musicTrackCount", rep.musicTrackCount == 1, "tracks=" + rep.musicTrackCount);
    }

    private static void testValidZipArchiveStrictWorkshop(File root, byte[] png) throws Exception {
        File zip = new File(root, "valid_archive.zip");
        try (ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(zip))) {
            putText(zos, "mod-info.txt", "[mod]\ntitle: Zip Mod\n");
            putBytes(zos, "u.png", png);
            putText(zos, "u.ini",
                "[core]\nname: zip_tank\nprice: 100\nmaxHp: 100\nmass: 100\nradius: 10\n" +
                "[graphics]\nimage: u.png\n" +
                "[attack]\ncanAttack: false\n" +
                "[movement]\nmovementType: LAND\nmoveSpeed: 1.0\n");
        }
        ValidationReport rep = RwModValidator.validate(zip, new ValidationOptions().setStrictWorkshop(true));
        assertTrue("valid_zip.valid", rep.isValid(), rep.toHumanString(true));
        assertContains("valid_zip.warn_ext", rep.getWarnings(), ".rwmod");
    }

    private static void testMinVersionTooHigh(File root, byte[] png) throws Exception {
        File dir = new File(root, "minver_fail");
        writeMinimalModDir(dir, png, "[mod]\ntitle: Future Mod\nminVersion: 9.99\n", minimalUnitIni("future_tank", "body.png"));
        ValidationReport rep = RwModValidator.validate(dir, new ValidationOptions().setGameVersion("1.15"));
        assertTrue("minVersion_too_high.invalid", !rep.isValid(), rep.toHumanString(true));
        assertContains("minVersion_too_high.msg", rep.getErrors(), "9.99");
    }

    private static void testDirectoryNamedRwmod(File root) throws Exception {
        File dir = new File(root, "folder_ending_in.rwmod");
        dir.mkdirs();
        Files.write(new File(dir, "mod-info.txt").toPath(), "[mod]\ntitle: BadDir\n".getBytes(StandardCharsets.UTF_8));
        ValidationReport rep = RwModValidator.validate(dir, new ValidationOptions());
        assertTrue("dir_named_rwmod.invalid", !rep.isValid(), rep.toHumanString(true));
    }

    private static void testCorruptArchive(File root) throws Exception {
        File bad = new File(root, "corrupt.rwmod");
        Files.write(bad.toPath(), "not-a-zip-file".getBytes(StandardCharsets.UTF_8));
        ValidationReport rep = RwModValidator.validate(bad, new ValidationOptions());
        assertTrue("corrupt_archive.invalid", !rep.isValid(), rep.toHumanString(true));
    }

    private static void testNestedModInfoHint(File root) throws Exception {
        File dir = new File(root, "nested_modinfo");
        File deep = new File(dir, "outer/inner");
        deep.mkdirs();
        Files.write(new File(deep, "mod-info.txt").toPath(), "[mod]\ntitle: Nested\n".getBytes(StandardCharsets.UTF_8));
        ValidationReport rep = RwModValidator.validate(dir, new ValidationOptions());
        assertTrue("nested_modinfo.invalid", !rep.isValid(), rep.toHumanString(true));
        assertContains("nested_modinfo.hint", rep.getErrors(), "nested at");
    }

    private static void testMissingModInfoStrictWorkshop(File root, byte[] png) throws Exception {
        File dir = new File(root, "no_modinfo");
        writeMinimalModDir(dir, png, null, minimalUnitIni("no_info_tank", "body.png"));
        ValidationReport rep = RwModValidator.validate(dir, new ValidationOptions().setStrictWorkshop(true));
        assertTrue("missing_modinfo_strict.invalid", !rep.isValid(), rep.toHumanString(true));
        assertContains("missing_modinfo_strict.msg", rep.getErrors(), "mod-info.txt");
    }

    private static void testMissingThumbnail(File root) throws Exception {
        File dir = new File(root, "missing_thumb");
        byte[] png = createPng(16, 16);
        writeMinimalModDir(dir, png, "[mod]\ntitle: Missing Thumb\nthumbnail: nonexistent.png\n", minimalUnitIni("t1", "body.png"));
        ValidationReport rep = RwModValidator.validate(dir, new ValidationOptions());
        assertTrue("missing_thumb.invalid", !rep.isValid(), rep.toHumanString(true));
        assertContains("missing_thumb.msg", rep.getErrors(), "thumbnail");
    }

    private static void testCorruptThumbnail(File root) throws Exception {
        File dir = new File(root, "corrupt_thumb");
        byte[] png = createPng(16, 16);
        writeMinimalModDir(dir, png, "[mod]\ntitle: Bad Thumb\nthumbnail: bad.png\n", minimalUnitIni("t2", "body.png"));
        Files.write(new File(dir, "bad.png").toPath(), "garbage".getBytes(StandardCharsets.UTF_8));
        ValidationReport rep = RwModValidator.validate(dir, new ValidationOptions());
        assertTrue("corrupt_thumb.invalid", !rep.isValid(), rep.toHumanString(true));
        assertContains("corrupt_thumb.msg", rep.getErrors(), "thumbnail");
    }

    private static void testUnusedIniKey(File root, byte[] png) throws Exception {
        File dir = new File(root, "unused_key");
        String ini = minimalUnitIni("unused_tank", "body.png") + "bogusUnknownKey: 999\n";
        writeMinimalModDir(dir, png, "[mod]\ntitle: UnusedKey\n", ini);
        ValidationReport rep = RwModValidator.validate(dir, new ValidationOptions());
        assertTrue("unused_key.invalid", !rep.isValid(), rep.toHumanString(true));
        assertContains("unused_key.msg", rep.getErrors(), "was not used");
    }

    private static void testInvalidLogicBoolean(File root, byte[] png) throws Exception {
        File dir = new File(root, "bad_lb");
        String ini = minimalUnitIni("bad_lb_tank", "body.png") +
            "[action_bad]\ntext: Bad\nisVisible: self.totallyFakeFunction123()\n";
        writeMinimalModDir(dir, png, "[mod]\ntitle: BadLB\n", ini);
        ValidationReport rep = RwModValidator.validate(dir, new ValidationOptions());
        assertTrue("invalid_lb.invalid", !rep.isValid(), rep.toHumanString(true));
    }

    private static void testMissingOrCorruptUnitImage(File root) throws Exception {
        File dir = new File(root, "missing_img");
        writeMinimalModDir(dir, null, "[mod]\ntitle: MissingImg\n", minimalUnitIni("no_img_tank", "missing.png"));
        ValidationReport rep = RwModValidator.validate(dir, new ValidationOptions());
        assertTrue("missing_unit_img.invalid", !rep.isValid(), rep.toHumanString(true));
    }

    private static void testPathTraversalInCopyFrom(File root, byte[] png) throws Exception {
        File dir = new File(root, "traversal");
        String ini = "[core]\nname: trav_tank\ncopyFrom: ../../secret.ini\n" +
            "price: 10\nmaxHp: 10\nmass: 10\nradius: 5\n" +
            "[graphics]\nimage: body.png\n[attack]\ncanAttack: false\n" +
            "[movement]\nmovementType: LAND\nmoveSpeed: 1\n";
        writeMinimalModDir(dir, png, "[mod]\ntitle: Trav\n", ini);
        ValidationReport rep = RwModValidator.validate(dir, new ValidationOptions());
        assertTrue("path_traversal.invalid", !rep.isValid(), rep.toHumanString(true));
        assertContains("path_traversal.msg", rep.getErrors(), "..");
    }

    private static void testBrokenCrossUnitRef(File root, byte[] png) throws Exception {
        File dir = new File(root, "broken_ref");
        String ini = minimalUnitIni("ref_tank", "body.png") +
            "[action_conv]\n" +
            "text: Morph\n" +
            "convertTo: nonexistent_unit_xyz\n";
        writeMinimalModDir(dir, png, "[mod]\ntitle: BrokenRef\n", ini);
        ValidationReport rep = RwModValidator.validate(dir, new ValidationOptions());
        assertTrue("broken_cross_ref.invalid", !rep.isValid(), rep.toHumanString(true));
        assertContains("broken_cross_ref.msg", rep.getErrors(), "nonexistent_unit_xyz");

        File dirWarn = new File(root, "broken_builtfrom_warn");
        String iniWarn = minimalUnitIni("ref_tank2", "body.png") +
            "[core]\nbuiltFrom_1_name: nonexistent_factory_xyz\nbuiltFrom_1_pos: 1\n";
        writeMinimalModDir(dirWarn, png, "[mod]\ntitle: BuiltFromWarn\n", iniWarn);
        ValidationReport repWarn = RwModValidator.validate(dirWarn, new ValidationOptions());
        assertTrue("broken_builtfrom_warn.valid", repWarn.isValid(), repWarn.toHumanString(true));
        assertContains("broken_builtfrom_warn.msg", repWarn.getWarnings(), "nonexistent_factory_xyz");
    }

    private static void testStrictLevelTagSpace(File root, byte[] png) throws Exception {
        File dir = new File(root, "strict_level");
        String ini =
            "[core]\nname: strict_tank\nprice: 100\nmaxHp: 100\nmass: 100\nradius: 10\n" +
            "strictLevel: 1\n" +
            "tags: bad tag\n" +
            "[graphics]\nimage: body.png\n[attack]\ncanAttack: false\n" +
            "[movement]\nmovementType: LAND\nmoveSpeed: 1\n";
        writeMinimalModDir(dir, png, "[mod]\ntitle: StrictLevel\n", ini);
        ValidationReport rep = RwModValidator.validate(dir, new ValidationOptions());
        assertTrue("strict_level.invalid", !rep.isValid(), rep.toHumanString(true));
        assertContains("strict_level.msg", rep.getErrors(), "strictLevel");
    }

    private static void testInvalidEffectStripIndex(File root, byte[] png) throws Exception {
        File dir = new File(root, "bad_strip");
        String ini = minimalUnitIni("strip_tank", "body.png") +
            "[effect_bad]\nstripIndex: totally_unknown_strip_name\n";
        writeMinimalModDir(dir, png, "[mod]\ntitle: BadStrip\n", ini);
        ValidationReport rep = RwModValidator.validate(dir, new ValidationOptions());
        assertTrue("bad_strip.invalid", !rep.isValid(), rep.toHumanString(true));
        assertContains("bad_strip.msg", rep.getErrors(), "totally_unknown_strip_name");
    }

    private static void testMissingMusicOggs(File root, byte[] png) throws Exception {
        File dir = new File(root, "bad_music");
        new File(dir, "empty_music").mkdirs();
        writeMinimalModDir(dir, png, "[mod]\ntitle: BadMusic\n[music]\nsourceFolder: empty_music\n",
            minimalUnitIni("music_tank", "body.png"));
        ValidationReport rep = RwModValidator.validate(dir, new ValidationOptions());
        assertTrue("bad_music.invalid", !rep.isValid(), rep.toHumanString(true));
        assertContains("bad_music.msg", rep.getErrors(), ".ogg");
    }

    private static void testDuplicateHiddenActionKey(File root, byte[] png) throws Exception {
        File dir = new File(root, "dup_hidden_action");
        String ini = minimalUnitIni("dup_tank", "body.png") +
            "[hiddenAction_dup]\naddResources: credits=1\n" +
            "[hiddenAction_dup]\naddResources: credits=2\n";
        writeMinimalModDir(dir, png, "[mod]\ntitle: DupHiddenAction\n", ini);
        ValidationReport rep = RwModValidator.validate(dir, new ValidationOptions());
        assertTrue("dup_hidden_action.invalid", !rep.isValid(), rep.toHumanString(true));
        assertContains("dup_hidden_action.msg", rep.getErrors(), "repeated");
    }

    private static void testCliExitCodesAndJson(File root, byte[] png) throws Exception {
        File dir = new File(root, "cli_ok");
        writeMinimalModDir(dir, png, "[mod]\ntitle: CLI Ok\n", minimalUnitIni("cli_tank", "body.png"));
        int okCode = Main.run(new String[]{"--json", dir.getAbsolutePath()});
        assertTrue("cli_ok.exit0", okCode == 0, "exit=" + okCode);

        int badArgs = Main.run(new String[]{"--nonexistent-flag"});
        assertTrue("cli_bad_args.exit2", badArgs == 2, "exit=" + badArgs);

        int missingTarget = Main.run(new String[]{new File(root, "does_not_exist.rwmod").getAbsolutePath()});
        assertTrue("cli_missing_target.exit1", missingTarget == 1, "exit=" + missingTarget);
    }

    private static void writeMinimalModDir(File dir, byte[] png, String modInfo, String unitIni) throws IOException {
        dir.mkdirs();
        if (modInfo != null) {
            Files.write(new File(dir, "mod-info.txt").toPath(), modInfo.getBytes(StandardCharsets.UTF_8));
        }
        if (png != null) {
            Files.write(new File(dir, "body.png").toPath(), png);
        }
        Files.write(new File(dir, "unit.ini").toPath(), unitIni.getBytes(StandardCharsets.UTF_8));
    }

    private static String minimalUnitIni(String name, String img) {
        return "[core]\nname: " + name + "\nprice: 100\nmaxHp: 100\nmass: 100\nradius: 10\n" +
            "[graphics]\nimage: " + img + "\n" +
            "[attack]\ncanAttack: false\n" +
            "[movement]\nmovementType: LAND\nmoveSpeed: 1.0\n";
    }

    private static byte[] createPng(int w, int h) throws IOException {
        BufferedImage img = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ImageIO.write(img, "PNG", baos);
        return baos.toByteArray();
    }

    private static void putText(ZipOutputStream zos, String name, String content) throws IOException {
        putBytes(zos, name, content.getBytes(StandardCharsets.UTF_8));
    }

    private static void putBytes(ZipOutputStream zos, String name, byte[] data) throws IOException {
        zos.putNextEntry(new ZipEntry(name));
        zos.write(data);
        zos.closeEntry();
    }

    private static void assertTrue(String name, boolean cond, String detail) {
        if (cond) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.err.println("FAIL: " + name + " -> " + detail);
        }
    }

    private static void assertContains(String name, List<String> lines, String needle) {
        for (String line : lines) {
            if (line != null && line.contains(needle)) {
                passed++;
                System.out.println("PASS: " + name);
                return;
            }
        }
        failed++;
        System.err.println("FAIL: " + name + " -> expected substring '" + needle + "' in " + lines);
    }

    private static void deleteRecursively(File f) {
        if (f == null || !f.exists()) return;
        if (f.isDirectory()) {
            File[] children = f.listFiles();
            if (children != null) {
                for (File c : children) {
                    deleteRecursively(c);
                }
            }
        }
        f.delete();
    }
}
