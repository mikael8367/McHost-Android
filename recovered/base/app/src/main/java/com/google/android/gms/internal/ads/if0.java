package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import android.util.JsonReader;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class if0 extends uh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w20 f9034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final wy0 f9035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f9036c;

    public if0(w20 w20Var, wy0 wy0Var) {
        super("com.google.android.gms.ads.internal.h5.client.IH5AdsManager");
        this.f9036c = new HashMap();
        this.f9034a = w20Var;
        this.f9035b = wy0Var;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static v7.b3 i4(HashMap map) {
        int i4;
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        ArrayList arrayList = new ArrayList();
        Bundle bundle3 = new Bundle();
        Bundle bundle4 = new Bundle();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        String str = (String) map.get("ad_request");
        boolean zNextBoolean = false;
        int i10 = -1;
        String str2 = null;
        int iNextInt = 60000;
        if (str == null) {
            return new v7.b3(8, -1L, bundle2, -1, arrayList, false, -1, false, null, null, null, null, bundle3, bundle4, arrayList2, null, null, false, null, -1, null, arrayList3, 60000, null, 0, 0L, 0L, -1);
        }
        JsonReader jsonReader = new JsonReader(new StringReader(Uri.decode(str)));
        try {
            jsonReader.beginObject();
            i4 = -1;
            while (jsonReader.hasNext()) {
                try {
                    String strNextName = jsonReader.nextName();
                    switch (strNextName.hashCode()) {
                        case -1289032093:
                            if (!strNextName.equals(HandleInvocationsFromAdViewer.KEY_EXTRAS)) {
                                jsonReader.skipValue();
                            } else {
                                jsonReader.beginObject();
                                Bundle bundle5 = new Bundle();
                                while (jsonReader.hasNext()) {
                                    bundle5.putString(jsonReader.nextName(), jsonReader.nextString());
                                }
                                jsonReader.endObject();
                                bundle2 = bundle5;
                            }
                            break;
                        case -839117230:
                            if (!strNextName.equals("isTestDevice")) {
                                jsonReader.skipValue();
                            } else {
                                zNextBoolean = jsonReader.nextBoolean();
                            }
                            break;
                        case -733436947:
                            if (!strNextName.equals("tagForUnderAgeOfConsent")) {
                                jsonReader.skipValue();
                            } else if (!jsonReader.nextBoolean()) {
                                i4 = 0;
                            } else {
                                i4 = 1;
                            }
                            break;
                        case -99890337:
                            if (!strNextName.equals("httpTimeoutMillis")) {
                                jsonReader.skipValue();
                            } else {
                                iNextInt = jsonReader.nextInt();
                            }
                            break;
                        case 523149226:
                            if (!strNextName.equals("keywords")) {
                                jsonReader.skipValue();
                            } else {
                                jsonReader.beginArray();
                                ArrayList arrayList4 = new ArrayList();
                                while (jsonReader.hasNext()) {
                                    arrayList4.add(jsonReader.nextString());
                                }
                                jsonReader.endArray();
                                arrayList = arrayList4;
                            }
                            break;
                        case 597632527:
                            if (!strNextName.equals("maxAdContentRating")) {
                                jsonReader.skipValue();
                            } else {
                                String strNextString = jsonReader.nextString();
                                if (p7.p.f29754d.contains(strNextString)) {
                                    str2 = strNextString;
                                }
                            }
                            break;
                        case 1411582723:
                            if (!strNextName.equals("tagForChildDirectedTreatment")) {
                                jsonReader.skipValue();
                            } else if (!jsonReader.nextBoolean()) {
                                i10 = 0;
                            } else {
                                i10 = 1;
                            }
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                } catch (IOException unused) {
                    int i11 = z7.z.f37050b;
                    a8.m.a("Ad Request json was malformed, parsing ended early.");
                }
            }
            jsonReader.endObject();
        } catch (IOException unused2) {
            i4 = -1;
        }
        int i12 = i4;
        ArrayList arrayList5 = arrayList;
        String str3 = str2;
        int i13 = iNextInt;
        new Bundle();
        Bundle bundle6 = bundle3.getBundle("com.google.ads.mediation.admob.AdMobAdapter");
        if (bundle6 == null) {
            bundle3.putBundle("com.google.ads.mediation.admob.AdMobAdapter", bundle2);
            bundle = bundle2;
        } else {
            bundle = bundle6;
        }
        return new v7.b3(8, -1L, bundle, -1, arrayList5, zNextBoolean, i10, false, null, null, null, null, bundle3, bundle4, arrayList2, null, null, false, null, i12, str3, arrayList3, i13, null, 0, 0L, 0L, -1);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:31:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:36:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:43:0x0109  */
    /* JADX WARN: Code duplicated, block: B:44:0x0111  */
    /* JADX WARN: Code duplicated, block: B:46:0x011d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0125  */
    /* JADX WARN: Code duplicated, block: B:48:0x017e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0186  */
    /* JADX WARN: Code duplicated, block: B:52:0x0192  */
    /* JADX WARN: Code duplicated, block: B:53:0x0199  */
    /* JADX WARN: Code duplicated, block: B:54:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:56:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:58:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:59:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:60:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:62:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:64:0x0211  */
    /* JADX WARN: Code duplicated, block: B:65:0x0219  */
    /* JADX WARN: Code duplicated, block: B:67:0x0223  */
    /* JADX WARN: Code duplicated, block: B:68:0x022b  */
    /* JADX WARN: Code duplicated, block: B:70:0x0238  */
    /* JADX WARN: Code duplicated, block: B:71:0x0240  */
    /* JADX WARN: Code duplicated, block: B:72:0x0293  */
    /* JADX WARN: Code duplicated, block: B:74:0x029b  */
    /* JADX WARN: Code duplicated, block: B:76:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:77:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:78:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:80:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:82:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:83:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:84:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:86:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:88:0x030b  */
    /* JADX WARN: Code duplicated, block: B:89:0x0322  */
    /* JADX WARN: Code duplicated, block: B:90:0x0326  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        String str;
        boolean z2;
        long j;
        int iHashCode;
        w20 w20Var;
        gf0 gf0Var;
        gf0 gf0Var2;
        gf0 gf0Var3;
        Long lValueOf;
        String str2;
        gf0 gf0Var4;
        Long lValueOf2;
        gf0 gf0Var5;
        Long lValueOf3;
        String str3;
        HashMap map = this.f9036c;
        if (i4 == 1) {
            String string = parcel.readString();
            vh.f(parcel);
            ul ulVar = yl.Ib;
            wl wlVar = v7.r.f34166e.f34169c;
            if (((Boolean) wlVar.a(ulVar)).booleanValue()) {
                z7.z.k("Received H5 gmsg: ".concat(String.valueOf(string)));
                Uri uri = Uri.parse(string);
                z7.d0 d0Var = u7.k.C.f33309c;
                HashMap mapO = z7.d0.o(uri);
                String str4 = (String) mapO.get(HandleInvocationsFromAdViewer.KEY_ACTION);
                if (!TextUtils.isEmpty(str4)) {
                    int iHashCode2 = str4.hashCode();
                    wy0 wy0Var = this.f9035b;
                    if (iHashCode2 == 579053441) {
                        if (!str4.equals("dispose_all")) {
                            str = (String) mapO.get("obj_id");
                            Objects.requireNonNull(str);
                            j = Long.parseLong(str);
                            iHashCode = str4.hashCode();
                            z2 = true;
                            w20Var = this.f9034a;
                            switch (iHashCode) {
                                case -1790951212:
                                    if (str4.equals("show_interstitial_ad")) {
                                        a8.m.a("H5 gmsg contained invalid action: ".concat(str4));
                                    } else {
                                        gf0Var = (gf0) map.get(Long.valueOf(j));
                                        if (gf0Var == null) {
                                            gf0Var.zzb();
                                        } else {
                                            a8.m.a("Could not show H5 ad, object ID does not exist");
                                            wy0Var.getClass();
                                            fj fjVar = new fj("interstitial");
                                            fjVar.f8021a = Long.valueOf(j);
                                            fjVar.f8023c = "onNativeAdObjectNotAvailable";
                                            wy0Var.n(fjVar);
                                        }
                                    }
                                    break;
                                case -1266374734:
                                    if (str4.equals("show_rewarded_ad")) {
                                        a8.m.a("H5 gmsg contained invalid action: ".concat(str4));
                                    } else {
                                        gf0Var2 = (gf0) map.get(Long.valueOf(j));
                                        if (gf0Var2 == null) {
                                            gf0Var2.zzb();
                                        } else {
                                            a8.m.a("Could not show H5 ad, object ID does not exist");
                                            wy0Var.getClass();
                                            fj fjVar2 = new fj("rewarded");
                                            fjVar2.f8021a = Long.valueOf(j);
                                            fjVar2.f8023c = "onNativeAdObjectNotAvailable";
                                            wy0Var.n(fjVar2);
                                        }
                                    }
                                    break;
                                case -257098725:
                                    if (str4.equals("load_rewarded_ad")) {
                                        a8.m.a("H5 gmsg contained invalid action: ".concat(str4));
                                    } else {
                                        gf0Var3 = (gf0) map.get(Long.valueOf(j));
                                        if (gf0Var3 == null) {
                                            gf0Var3.a(i4(mapO));
                                        } else {
                                            a8.m.a("Could not load H5 ad, object ID does not exist");
                                            wy0Var.getClass();
                                            fj fjVar3 = new fj("rewarded");
                                            fjVar3.f8021a = Long.valueOf(j);
                                            fjVar3.f8023c = "onNativeAdObjectNotAvailable";
                                            wy0Var.n(fjVar3);
                                        }
                                    }
                                    break;
                                case 393881811:
                                    if (str4.equals("create_interstitial_ad")) {
                                        a8.m.a("H5 gmsg contained invalid action: ".concat(str4));
                                    } else if (map.size() >= ((Integer) wlVar.a(yl.Jb)).intValue()) {
                                        lValueOf = Long.valueOf(j);
                                        if (map.containsKey(lValueOf)) {
                                            str2 = (String) mapO.get("ad_unit");
                                            if (TextUtils.isEmpty(str2)) {
                                                q20 q20Var = w20Var.f14044c;
                                                w20 w20Var2 = w20Var.f14045d;
                                                str2.getClass();
                                                map.put(lValueOf, new kf0(j, w20Var2.f14042a, new wy0(w20Var2.f14043b, 24), q20Var, str2));
                                                wy0Var.getClass();
                                                fj fjVar4 = new fj("creation");
                                                fjVar4.f8021a = Long.valueOf(j);
                                                fjVar4.f8023c = "nativeObjectCreated";
                                                wy0Var.n(fjVar4);
                                                StringBuilder sb2 = new StringBuilder(String.valueOf(j).length() + 39 + str2.length());
                                                s.f0.x(sb2, "Created H5 interstitial #", j, " with ad unit ");
                                                sb2.append(str2);
                                                z7.z.k(sb2.toString());
                                            } else {
                                                a8.m.f("Could not create H5 ad, missing ad unit id");
                                                wy0Var.m(j);
                                            }
                                        } else {
                                            a8.m.a("Could not create H5 ad, object ID already exists");
                                            wy0Var.m(j);
                                        }
                                    } else {
                                        a8.m.f("Could not create H5 ad, too many existing objects");
                                        wy0Var.m(j);
                                    }
                                    break;
                                case 585513149:
                                    if (str4.equals("load_interstitial_ad")) {
                                        a8.m.a("H5 gmsg contained invalid action: ".concat(str4));
                                    } else {
                                        gf0Var4 = (gf0) map.get(Long.valueOf(j));
                                        if (gf0Var4 == null) {
                                            gf0Var4.a(i4(mapO));
                                        } else {
                                            a8.m.a("Could not load H5 ad, object ID does not exist");
                                            wy0Var.getClass();
                                            fj fjVar5 = new fj("interstitial");
                                            fjVar5.f8021a = Long.valueOf(j);
                                            fjVar5.f8023c = "onNativeAdObjectNotAvailable";
                                            wy0Var.n(fjVar5);
                                        }
                                    }
                                    break;
                                case 1671767583:
                                    if (str4.equals("dispose")) {
                                        a8.m.a("H5 gmsg contained invalid action: ".concat(str4));
                                    } else {
                                        lValueOf2 = Long.valueOf(j);
                                        gf0Var5 = (gf0) map.get(lValueOf2);
                                        if (gf0Var5 == null) {
                                            gf0Var5.zzc();
                                            map.remove(lValueOf2);
                                            StringBuilder sb3 = new StringBuilder(String.valueOf(j).length() + 16);
                                            sb3.append("Disposed H5 ad #");
                                            sb3.append(j);
                                            z7.z.k(sb3.toString());
                                        } else {
                                            a8.m.a("Could not dispose H5 ad, object ID does not exist");
                                        }
                                    }
                                    break;
                                case 2109237041:
                                    if (str4.equals("create_rewarded_ad")) {
                                        a8.m.a("H5 gmsg contained invalid action: ".concat(str4));
                                    } else if (map.size() >= ((Integer) wlVar.a(yl.Jb)).intValue()) {
                                        lValueOf3 = Long.valueOf(j);
                                        if (map.containsKey(lValueOf3)) {
                                            str3 = (String) mapO.get("ad_unit");
                                            if (TextUtils.isEmpty(str3)) {
                                                q20 q20Var2 = w20Var.f14044c;
                                                w20 w20Var3 = w20Var.f14045d;
                                                str3.getClass();
                                                map.put(lValueOf3, new nf0(j, w20Var3.f14042a, new wy0(w20Var3.f14043b, 24), q20Var2, str3));
                                                wy0Var.getClass();
                                                fj fjVar6 = new fj("creation");
                                                fjVar6.f8021a = Long.valueOf(j);
                                                fjVar6.f8023c = "nativeObjectCreated";
                                                wy0Var.n(fjVar6);
                                                StringBuilder sb4 = new StringBuilder(String.valueOf(j).length() + 35 + str3.length());
                                                s.f0.x(sb4, "Created H5 rewarded #", j, " with ad unit ");
                                                sb4.append(str3);
                                                z7.z.k(sb4.toString());
                                            } else {
                                                a8.m.f("Could not create H5 ad, missing ad unit id");
                                                wy0Var.m(j);
                                            }
                                        } else {
                                            a8.m.a("Could not create H5 ad, object ID already exists");
                                            wy0Var.m(j);
                                        }
                                    } else {
                                        a8.m.f("Could not create H5 ad, too many existing objects");
                                        wy0Var.m(j);
                                    }
                                    break;
                                default:
                                    a8.m.a("H5 gmsg contained invalid action: ".concat(str4));
                                    break;
                            }
                        } else {
                            Iterator it = map.values().iterator();
                            while (it.hasNext()) {
                                ((gf0) it.next()).zzc();
                            }
                            map.clear();
                        }
                    } else if (iHashCode2 == 871091088 && str4.equals("initialize")) {
                        map.clear();
                        wy0Var.getClass();
                        wy0Var.n(new fj("initialize"));
                    } else {
                        str = (String) mapO.get("obj_id");
                        try {
                            Objects.requireNonNull(str);
                            j = Long.parseLong(str);
                            iHashCode = str4.hashCode();
                            z2 = true;
                            w20Var = this.f9034a;
                            switch (iHashCode) {
                                case -1790951212:
                                    if (str4.equals("show_interstitial_ad")) {
                                        a8.m.a("H5 gmsg contained invalid action: ".concat(str4));
                                    } else {
                                        gf0Var = (gf0) map.get(Long.valueOf(j));
                                        if (gf0Var == null) {
                                            gf0Var.zzb();
                                        } else {
                                            a8.m.a("Could not show H5 ad, object ID does not exist");
                                            wy0Var.getClass();
                                            fj fjVar7 = new fj("interstitial");
                                            fjVar7.f8021a = Long.valueOf(j);
                                            fjVar7.f8023c = "onNativeAdObjectNotAvailable";
                                            wy0Var.n(fjVar7);
                                        }
                                    }
                                    break;
                                case -1266374734:
                                    if (str4.equals("show_rewarded_ad")) {
                                        a8.m.a("H5 gmsg contained invalid action: ".concat(str4));
                                    } else {
                                        gf0Var2 = (gf0) map.get(Long.valueOf(j));
                                        if (gf0Var2 == null) {
                                            gf0Var2.zzb();
                                        } else {
                                            a8.m.a("Could not show H5 ad, object ID does not exist");
                                            wy0Var.getClass();
                                            fj fjVar8 = new fj("rewarded");
                                            fjVar8.f8021a = Long.valueOf(j);
                                            fjVar8.f8023c = "onNativeAdObjectNotAvailable";
                                            wy0Var.n(fjVar8);
                                        }
                                    }
                                    break;
                                case -257098725:
                                    if (str4.equals("load_rewarded_ad")) {
                                        a8.m.a("H5 gmsg contained invalid action: ".concat(str4));
                                    } else {
                                        gf0Var3 = (gf0) map.get(Long.valueOf(j));
                                        if (gf0Var3 == null) {
                                            gf0Var3.a(i4(mapO));
                                        } else {
                                            a8.m.a("Could not load H5 ad, object ID does not exist");
                                            wy0Var.getClass();
                                            fj fjVar9 = new fj("rewarded");
                                            fjVar9.f8021a = Long.valueOf(j);
                                            fjVar9.f8023c = "onNativeAdObjectNotAvailable";
                                            wy0Var.n(fjVar9);
                                        }
                                    }
                                    break;
                                case 393881811:
                                    if (str4.equals("create_interstitial_ad")) {
                                        a8.m.a("H5 gmsg contained invalid action: ".concat(str4));
                                    } else if (map.size() >= ((Integer) wlVar.a(yl.Jb)).intValue()) {
                                        lValueOf = Long.valueOf(j);
                                        if (map.containsKey(lValueOf)) {
                                            str2 = (String) mapO.get("ad_unit");
                                            if (TextUtils.isEmpty(str2)) {
                                                q20 q20Var3 = w20Var.f14044c;
                                                w20 w20Var4 = w20Var.f14045d;
                                                str2.getClass();
                                                map.put(lValueOf, new kf0(j, w20Var4.f14042a, new wy0(w20Var4.f14043b, 24), q20Var3, str2));
                                                wy0Var.getClass();
                                                fj fjVar10 = new fj("creation");
                                                fjVar10.f8021a = Long.valueOf(j);
                                                fjVar10.f8023c = "nativeObjectCreated";
                                                wy0Var.n(fjVar10);
                                                StringBuilder sb5 = new StringBuilder(String.valueOf(j).length() + 39 + str2.length());
                                                s.f0.x(sb5, "Created H5 interstitial #", j, " with ad unit ");
                                                sb5.append(str2);
                                                z7.z.k(sb5.toString());
                                            } else {
                                                a8.m.f("Could not create H5 ad, missing ad unit id");
                                                wy0Var.m(j);
                                            }
                                        } else {
                                            a8.m.a("Could not create H5 ad, object ID already exists");
                                            wy0Var.m(j);
                                        }
                                    } else {
                                        a8.m.f("Could not create H5 ad, too many existing objects");
                                        wy0Var.m(j);
                                    }
                                    break;
                                case 585513149:
                                    if (str4.equals("load_interstitial_ad")) {
                                        a8.m.a("H5 gmsg contained invalid action: ".concat(str4));
                                    } else {
                                        gf0Var4 = (gf0) map.get(Long.valueOf(j));
                                        if (gf0Var4 == null) {
                                            gf0Var4.a(i4(mapO));
                                        } else {
                                            a8.m.a("Could not load H5 ad, object ID does not exist");
                                            wy0Var.getClass();
                                            fj fjVar11 = new fj("interstitial");
                                            fjVar11.f8021a = Long.valueOf(j);
                                            fjVar11.f8023c = "onNativeAdObjectNotAvailable";
                                            wy0Var.n(fjVar11);
                                        }
                                    }
                                    break;
                                case 1671767583:
                                    if (str4.equals("dispose")) {
                                        a8.m.a("H5 gmsg contained invalid action: ".concat(str4));
                                    } else {
                                        lValueOf2 = Long.valueOf(j);
                                        gf0Var5 = (gf0) map.get(lValueOf2);
                                        if (gf0Var5 == null) {
                                            gf0Var5.zzc();
                                            map.remove(lValueOf2);
                                            StringBuilder sb6 = new StringBuilder(String.valueOf(j).length() + 16);
                                            sb6.append("Disposed H5 ad #");
                                            sb6.append(j);
                                            z7.z.k(sb6.toString());
                                        } else {
                                            a8.m.a("Could not dispose H5 ad, object ID does not exist");
                                        }
                                    }
                                    break;
                                case 2109237041:
                                    if (str4.equals("create_rewarded_ad")) {
                                        a8.m.a("H5 gmsg contained invalid action: ".concat(str4));
                                    } else if (map.size() >= ((Integer) wlVar.a(yl.Jb)).intValue()) {
                                        lValueOf3 = Long.valueOf(j);
                                        if (map.containsKey(lValueOf3)) {
                                            str3 = (String) mapO.get("ad_unit");
                                            if (TextUtils.isEmpty(str3)) {
                                                q20 q20Var4 = w20Var.f14044c;
                                                w20 w20Var5 = w20Var.f14045d;
                                                str3.getClass();
                                                map.put(lValueOf3, new nf0(j, w20Var5.f14042a, new wy0(w20Var5.f14043b, 24), q20Var4, str3));
                                                wy0Var.getClass();
                                                fj fjVar12 = new fj("creation");
                                                fjVar12.f8021a = Long.valueOf(j);
                                                fjVar12.f8023c = "nativeObjectCreated";
                                                wy0Var.n(fjVar12);
                                                StringBuilder sb7 = new StringBuilder(String.valueOf(j).length() + 35 + str3.length());
                                                s.f0.x(sb7, "Created H5 rewarded #", j, " with ad unit ");
                                                sb7.append(str3);
                                                z7.z.k(sb7.toString());
                                            } else {
                                                a8.m.f("Could not create H5 ad, missing ad unit id");
                                                wy0Var.m(j);
                                            }
                                        } else {
                                            a8.m.a("Could not create H5 ad, object ID already exists");
                                            wy0Var.m(j);
                                        }
                                    } else {
                                        a8.m.f("Could not create H5 ad, too many existing objects");
                                        wy0Var.m(j);
                                    }
                                    break;
                                default:
                                    a8.m.a("H5 gmsg contained invalid action: ".concat(str4));
                                    break;
                            }
                        } catch (NullPointerException | NumberFormatException unused) {
                            z2 = true;
                            a8.m.a("H5 gmsg did not contain a valid object id: ".concat(String.valueOf(str)));
                        }
                    }
                } else {
                    a8.m.a("H5 gmsg did not contain an action");
                }
            }
            parcel2.writeNoException();
            return z2;
        }
        if (i4 != 2) {
            return false;
        }
        map.clear();
        z2 = true;
        parcel2.writeNoException();
        return z2;
    }
}
