package io.redskap.swagger.brake.maven;

import java.util.Collections;
import java.util.Locale;

import io.redskap.swagger.brake.runner.Options;
import io.redskap.swagger.brake.runner.OutputFormat;

public class OptionsFactory {
    public static Options create(RunnerParameter parameter) {
        Options options = new Options();
        options.setMavenRepoUrl(parameter.getMavenRepoUrl());
        options.setMavenRepoUsername(parameter.getMavenRepoUsername());
        options.setMavenRepoPassword(parameter.getMavenRepoPassword());
        options.setGroupId(parameter.getGroupId());
        options.setArtifactId(parameter.getArtifactId());
        options.setNewApiPath(parameter.getNewApi());
        options.setOutputFilePath(parameter.getOutputFilePath());
        options.setOutputFormats(Collections.singleton(resolveOutputFormat(parameter)));
        options.setDeprecatedApiDeletionAllowed(parameter.getDeprecatedApiDeletionAllowed());
        return options;
    }

    private static OutputFormat resolveOutputFormat(RunnerParameter parameter) {
        return OutputFormat.valueOf(parameter.getOutputFormat().toUpperCase(Locale.ROOT));
    }
}
