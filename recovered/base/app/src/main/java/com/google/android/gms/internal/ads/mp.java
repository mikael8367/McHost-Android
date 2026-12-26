package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import android.text.TextUtils;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.metadata.MediationMetaData;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class mp implements tp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f10666a = Pattern.compile("^[a-zA-Z]([a-zA-Z0-9]|:|-|_)*$");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Pattern f10667b = Pattern.compile("^[0-9]*(,[0-9]*)*$");

    @Override // com.google.android.gms.internal.ads.tp
    public final void e(Object obj, Map map) {
        u00 u00Var = (u00) obj;
        String str = (String) map.get(HandleInvocationsFromAdViewer.KEY_ACTION);
        boolean zEquals = "tick".equals(str);
        Pattern pattern = f10666a;
        if (!zEquals) {
            if ("experiment".equals(str)) {
                String str2 = (String) map.get("value");
                if (TextUtils.isEmpty(str2)) {
                    int i4 = z7.z.f37050b;
                    a8.m.f("No value given for CSI experiment.");
                    return;
                }
                if (!((Boolean) v7.r.f34166e.f34169c.a(yl.T2)).booleanValue() || f10667b.matcher(str2).matches()) {
                    ((dm) u00Var.a().f11259c).c("e", str2);
                    return;
                } else {
                    int i10 = z7.z.f37050b;
                    a8.m.a("Invalid value given for CSI experiment. Should be a comma separated list of numbers.");
                    return;
                }
            }
            if ("extra".equals(str)) {
                String str3 = (String) map.get(MediationMetaData.KEY_NAME);
                String str4 = (String) map.get("value");
                if (TextUtils.isEmpty(str4)) {
                    int i11 = z7.z.f37050b;
                    a8.m.f("No value given for CSI extra.");
                    return;
                }
                if (TextUtils.isEmpty(str3)) {
                    int i12 = z7.z.f37050b;
                    a8.m.f("No name given for CSI extra.");
                    return;
                }
                if (!((Boolean) v7.r.f34166e.f34169c.a(yl.T2)).booleanValue() || pattern.matcher(str3).matches()) {
                    ((dm) u00Var.a().f11259c).c(str3, str4);
                    return;
                } else {
                    int i13 = z7.z.f37050b;
                    a8.m.a("Invalid name given for CSI extra. Should start with a letter and only alphanumerics, :, -, _ are allowed.");
                    return;
                }
            }
            return;
        }
        String str5 = (String) map.get("label");
        String str6 = (String) map.get("start_label");
        String str7 = (String) map.get("timestamp");
        if (TextUtils.isEmpty(str5)) {
            int i14 = z7.z.f37050b;
            a8.m.f("No label given for CSI tick.");
            return;
        }
        ul ulVar = yl.T2;
        v7.r rVar = v7.r.f34166e;
        if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue() && !pattern.matcher(str5).matches()) {
            int i15 = z7.z.f37050b;
            a8.m.a("Invalid label given for CSI tick. Should start with a letter and only alphanumerics, :, -, _ are allowed.");
            return;
        }
        if (TextUtils.isEmpty(str7)) {
            int i16 = z7.z.f37050b;
            a8.m.f("No timestamp given for CSI tick.");
            return;
        }
        try {
            long j = Long.parseLong(str7);
            u7.k kVar = u7.k.C;
            kVar.f33316k.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            kVar.f33316k.getClass();
            long jElapsedRealtime = (j - jCurrentTimeMillis) + SystemClock.elapsedRealtime();
            if (true == TextUtils.isEmpty(str6)) {
                str6 = "native:view_load";
            }
            if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue() && !pattern.matcher(str6).matches()) {
                int i17 = z7.z.f37050b;
                a8.m.a("Invalid start label given for CSI tick. Should start with a letter and only alphanumerics, :, -, _ are allowed.");
                return;
            }
            oa0 oa0VarA = u00Var.a();
            HashMap map2 = (HashMap) oa0VarA.f11258b;
            bm bmVar = (bm) map2.get(str6);
            String[] strArr = {str5};
            if (bmVar != null) {
                ((dm) oa0VarA.f11259c).a(bmVar, jElapsedRealtime, strArr);
            }
            map2.put(str5, new bm(jElapsedRealtime, null, null));
        } catch (NumberFormatException e10) {
            int i18 = z7.z.f37050b;
            a8.m.g("Malformed timestamp for CSI tick.", e10);
        }
    }
}
