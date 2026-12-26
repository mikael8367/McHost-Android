package com.llamalad7.mixinextras.utils;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:META-INF/jars/mixinextras-fabric-0.2.0-beta.5.jar:com/llamalad7/mixinextras/utils/PackageUtils.class */
public class PackageUtils {
    private static final Set<String> PACKAGES = (Set) Blackboard.getOrPut("MixinExtras_Packages", HashSet::new);
    private static final String PACKAGE = StringUtils.removeEnd(PackageUtils.class.getName(), ".utils.PackageUtils");

    public static void init() {
        PACKAGES.add(PACKAGE);
    }

    public static String getPackage() {
        return PACKAGE;
    }

    public static Set<String> getAllClassNames(String ourName) {
        String ourBinaryName = ourName.replace('/', '.');
        return (Set) PACKAGES.stream().map(it -> {
            return StringUtils.replaceOnce(ourBinaryName, PACKAGE, it);
        }).collect(Collectors.toSet());
    }
}
