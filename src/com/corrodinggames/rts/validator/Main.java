package com.corrodinggames.rts.validator;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

/**
 * CLI entry point for validating Rusted Warfare .rwmod files and mod folders.
 */
public class Main {

    public static void main(String[] args) {
        int code = run(args);
        System.exit(code);
    }

    public static int run(String[] args) {
        ValidationOptions options = new ValidationOptions();
        boolean json = false;
        List<File> targets = new ArrayList<File>();

        for (int i = 0; i < args.length; i++) {
            String arg = args[i];
            if ("-h".equals(arg) || "--help".equals(arg)) {
                printUsage();
                return 0;
            } else if ("--core-assets".equals(arg)) {
                if (i + 1 >= args.length) {
                    System.err.println("Error: --core-assets requires a directory path.");
                    return 2;
                }
                options.setCoreAssetsDir(new File(args[++i]));
            } else if ("--core-units".equals(arg)) {
                if (i + 1 >= args.length) {
                    System.err.println("Error: --core-units requires a directory path.");
                    return 2;
                }
                options.setCoreUnitsDir(new File(args[++i]));
            } else if ("--game-version".equals(arg)) {
                if (i + 1 >= args.length) {
                    System.err.println("Error: --game-version requires a version string (e.g. 1.15).");
                    return 2;
                }
                options.setGameVersion(args[++i]);
            } else if ("--strict-workshop".equals(arg)) {
                options.setStrictWorkshop(true);
            } else if ("--json".equals(arg)) {
                json = true;
            } else if ("-v".equals(arg) || "--verbose".equals(arg)) {
                options.setVerbose(true);
            } else if (arg.startsWith("-")) {
                System.err.println("Unknown option: " + arg);
                printUsage();
                return 2;
            } else {
                targets.add(new File(arg));
            }
        }

        if (targets.isEmpty()) {
            System.err.println("Error: at least one .rwmod archive or mod folder path is required.");
            printUsage();
            return 2;
        }

        boolean allValid = true;
        List<ValidationReport> reports = new ArrayList<ValidationReport>(targets.size());
        for (File target : targets) {
            ValidationReport report = RwModValidator.validate(target, options);
            reports.add(report);
            if (!report.isValid()) {
                allValid = false;
            }
        }

        if (json) {
            if (reports.size() == 1) {
                System.out.println(reports.get(0).toJson());
            } else {
                StringBuilder sb = new StringBuilder("[\n");
                for (int i = 0; i < reports.size(); i++) {
                    sb.append(reports.get(i).toJson());
                    if (i + 1 < reports.size()) sb.append(",");
                    sb.append("\n");
                }
                sb.append("]");
                System.out.println(sb.toString());
            }
        } else {
            for (ValidationReport report : reports) {
                System.out.print(report.toHumanString(options.isVerbose()));
            }
        }

        return allValid ? 0 : 1;
    }

    private static void printUsage() {
        System.out.println("Rusted Warfare (.rwmod) Standalone Mod Validator");
        System.out.println();
        System.out.println("Usage:");
        System.out.println("  java com.corrodinggames.rts.validator.Main [options] <mod-path...>");
        System.out.println();
        System.out.println("Options:");
        System.out.println("  --core-assets <dir>     Path to extracted game 'assets/' directory (containing units/)");
        System.out.println("  --core-units <dir>      Direct path to extracted game 'units/' directory");
        System.out.println("  --game-version <ver>    Simulated RW version for minVersion checks (default: 1.15)");
        System.out.println("  --strict-workshop       Require mod-info.txt and [mod]title");
        System.out.println("  --json                  Print structured JSON report");
        System.out.println("  -v, --verbose           Print detailed loader logs");
        System.out.println("  -h, --help              Show this help");
        System.out.println();
        System.out.println("Exit codes:");
        System.out.println("  0  All validated mods passed");
        System.out.println("  1  One or more mods failed validation");
        System.out.println("  2  Invalid CLI usage");
    }
}
