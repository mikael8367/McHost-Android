package com.mchost.compat.calc;

import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/* JADX INFO: loaded from: base.apk:mchost-compat/calc-server-role-261.jar:com/mchost/compat/calc/CalcRolePlan.class */
public final class CalcRolePlan {
    public final Map<String, String> hashes = new LinkedHashMap();
    public final Map<String, Set<String>> removals = new LinkedHashMap();

    public static CalcRolePlan parse(byte[] bArr) {
        if (bArr.length == 0 || bArr.length > 65536) {
            throw new IllegalStateException("Plan size");
        }
        CalcRolePlan calcRolePlan = new CalcRolePlan();
        for (String str : new String(bArr, StandardCharsets.UTF_8).split("\\r?\\n")) {
            String[] strArrSplit = str.split("\t", -1);
            if (strArrSplit.length != 3 || !strArrSplit[1].matches("net/jsa2025/calcmod/[A-Za-z0-9_/$]+")) {
                throw new IllegalStateException("Plan syntax");
            }
            if (strArrSplit[0].equals("CLASS")) {
                if (!strArrSplit[2].matches("[0-9a-f]{64}") || calcRolePlan.hashes.putIfAbsent(strArrSplit[1], strArrSplit[2]) != null) {
                    throw new IllegalStateException("Class digest or duplicate");
                }
                calcRolePlan.removals.put(strArrSplit[1], new TreeSet());
            } else if (strArrSplit[0].equals("REMOVE")) {
                if (!calcRolePlan.removals.containsKey(strArrSplit[1]) || strArrSplit[2].indexOf(40) < 1 || strArrSplit[2].indexOf(41) < 1 || !calcRolePlan.removals.get(strArrSplit[1]).add(strArrSplit[2])) {
                    throw new IllegalStateException("Method plan");
                }
            } else {
                throw new IllegalStateException("Unknown operation");
            }
        }
        if (calcRolePlan.hashes.size() == 24 && calcRolePlan.removals.values().stream().mapToInt((v0) -> {
            return v0.size();
        }).sum() == 94) {
            return calcRolePlan;
        }
        throw new IllegalStateException("Plan generation mismatch");
    }
}
