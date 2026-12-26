package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Parcelable;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class dr0 implements n70 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet f7368a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f7369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final gy f7370c;

    public dr0(Context context, gy gyVar) {
        this.f7369b = context;
        this.f7370c = gyVar;
    }

    public final synchronized void a(HashSet hashSet) {
        HashSet hashSet2 = this.f7368a;
        hashSet2.clear();
        hashSet2.addAll(hashSet);
    }

    /* JADX WARN: Code duplicated, block: B:80:0x00d4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final Bundle b() {
        String str;
        Bundle bundle;
        boolean z2;
        Bundle bundle2;
        gy gyVar = this.f7370c;
        Context context = this.f7369b;
        gyVar.getClass();
        HashSet<zx> hashSet = new HashSet();
        synchronized (gyVar.f8445a) {
            HashSet hashSet2 = gyVar.f8449e;
            hashSet.addAll(hashSet2);
            hashSet2.clear();
        }
        Bundle bundle3 = new Bundle();
        fy fyVar = gyVar.f8448d;
        zu zuVar = gyVar.f8447c;
        synchronized (zuVar) {
            str = (String) zuVar.f15779b;
        }
        synchronized (fyVar.f8129f) {
            try {
                bundle = new Bundle();
                if (!fyVar.f8132i.t()) {
                    bundle.putString("session_id", fyVar.f8131h);
                }
                bundle.putLong("basets", fyVar.f8125b);
                bundle.putLong("currts", fyVar.f8124a);
                bundle.putString("seq_num", str);
                bundle.putInt("preqs", fyVar.f8126c);
                bundle.putInt("preqs_in_session", fyVar.f8127d);
                bundle.putLong("time_in_session", fyVar.f8128e);
                bundle.putInt("pclick", fyVar.j);
                bundle.putInt("pimp", fyVar.f8133k);
                int i4 = wv.f14329a;
                Context applicationContext = context.getApplicationContext();
                if (applicationContext != null) {
                    context = applicationContext;
                }
                int identifier = context.getResources().getIdentifier("Theme.Translucent", "style", AndroidStaticDeviceInfoDataSource.PLATFORM_ANDROID);
                if (identifier == 0) {
                    int i10 = z7.z.f37050b;
                    a8.m.e("Please set theme of AdActivity to @android:style/Theme.Translucent to enable transparent background interstitial ad.");
                } else {
                    try {
                        if (identifier == context.getPackageManager().getActivityInfo(new ComponentName(context.getPackageName(), "com.google.android.gms.ads.AdActivity"), 0).theme) {
                            z2 = true;
                            bundle.putBoolean("support_transparent_background", z2);
                            synchronized (fyVar.f8129f) {
                                int i11 = fyVar.f8134l;
                            }
                            bundle.putInt("consent_form_action_identifier", i11);
                        } else {
                            int i12 = z7.z.f37050b;
                            a8.m.e("Please set theme of AdActivity to @android:style/Theme.Translucent to enable transparent background interstitial ad.");
                        }
                    } catch (PackageManager.NameNotFoundException unused) {
                        int i13 = z7.z.f37050b;
                        a8.m.f("Fail to fetch AdActivity theme");
                        a8.m.e("Please set theme of AdActivity to @android:style/Theme.Translucent to enable transparent background interstitial ad.");
                    }
                }
                z2 = false;
                bundle.putBoolean("support_transparent_background", z2);
                synchronized (fyVar.f8129f) {
                    int i14 = fyVar.f8134l;
                    bundle.putInt("consent_form_action_identifier", i14);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        bundle3.putBundle("app", bundle);
        Bundle bundle4 = new Bundle();
        Iterator it = gyVar.f8450f.iterator();
        if (it.hasNext()) {
            throw s.f0.l(it);
        }
        bundle3.putBundle("slots", bundle4);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        for (zx zxVar : hashSet) {
            synchronized (zxVar.f15819d) {
                try {
                    bundle2 = new Bundle();
                    bundle2.putString("seq_num", zxVar.f15820e);
                    bundle2.putString("slotid", zxVar.f15821f);
                    bundle2.putBoolean("ismediation", false);
                    bundle2.putLong("treq", zxVar.j);
                    bundle2.putLong("tresponse", zxVar.f15825k);
                    bundle2.putLong("timp", zxVar.f15822g);
                    bundle2.putLong("tload", zxVar.f15823h);
                    bundle2.putLong("pcc", zxVar.f15824i);
                    bundle2.putLong("tfetch", -1L);
                    ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                    for (yx yxVar : zxVar.f15818c) {
                        yxVar.getClass();
                        Bundle bundle5 = new Bundle();
                        bundle5.putLong("topen", yxVar.f15426a);
                        bundle5.putLong("tclose", yxVar.f15427b);
                        arrayList2.add(bundle5);
                    }
                    bundle2.putParcelableArrayList("tclick", arrayList2);
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            arrayList.add(bundle2);
        }
        bundle3.putParcelableArrayList("ads", arrayList);
        a(hashSet);
        return bundle3;
    }

    @Override // com.google.android.gms.internal.ads.n70
    public final synchronized void m(v7.z1 z1Var) {
        if (z1Var.f34185a != 3) {
            gy gyVar = this.f7370c;
            HashSet hashSet = this.f7368a;
            synchronized (gyVar.f8445a) {
                gyVar.f8449e.addAll(hashSet);
            }
        }
    }
}
