package com.unity3d.ads.core.data.datasource;

import cf.n5;
import kotlin.jvm.internal.m;
import vf.h;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidFIdExistenceDataSource implements FIdExistenceDataSource {
    private final String className;

    public AndroidFIdExistenceDataSource(String className) {
        m.f(className, "className");
        this.className = className;
    }

    @Override // com.unity3d.ads.core.data.datasource.FIdExistenceDataSource
    public boolean invoke() {
        Object objI;
        try {
            objI = Class.forName(this.className);
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        return !(objI instanceof h);
    }
}
