package com.unity3d.ads.core.data.datasource;

import android.content.Context;
import androidx.room.p0;
import cf.n5;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Iterator;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.m;
import vf.h;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidUnityBootConfigDataSource implements UnityBootConfigDataSource {
    private final Context context;

    public AndroidUnityBootConfigDataSource(Context context) {
        m.f(context, "context");
        this.context = context;
    }

    private static final r getValue$lambda$2$lambda$1$lambda$0(String str, c0 c0Var, String line) {
        m.f(line, "line");
        if (sg.r.Y(line, str, false)) {
            String strSubstring = line.substring(str.length());
            m.e(strSubstring, "substring(...)");
            c0Var.f26126a = strSubstring;
        }
        return r.f34459a;
    }

    @Override // com.unity3d.ads.core.data.datasource.UnityBootConfigDataSource
    public String getValue(String key) {
        Object objI;
        m.f(key, "key");
        try {
            String strConcat = key.concat("=");
            c0 c0Var = new c0();
            InputStream inputStreamOpen = this.context.getAssets().open("bin/Data/boot.config");
            try {
                m.c(inputStreamOpen);
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, sg.a.f32172a), 8192);
                try {
                    Iterator it = ((rg.a) p0.j(bufferedReader)).iterator();
                    while (it.hasNext()) {
                        getValue$lambda$2$lambda$1$lambda$0(strConcat, c0Var, (String) it.next());
                    }
                    bufferedReader.close();
                    inputStreamOpen.close();
                    objI = (String) c0Var.f26126a;
                    if (objI instanceof h) {
                        objI = null;
                    }
                    return (String) objI;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        v6.a.e(bufferedReader, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    v6.a.e(inputStreamOpen, th4);
                    throw th5;
                }
            }
        } catch (Throwable th6) {
            objI = n5.i(th6);
        }
    }
}
