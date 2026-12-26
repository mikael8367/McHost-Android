package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.res.AssetManager;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nd implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17490a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f17491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f17492c;

    public /* synthetic */ nd() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17490a) {
            case 0:
                Context context = ((ib) this.f17491b).f17325b;
                la.x xVar = od.f17520d;
                if (xVar == null) {
                    synchronized (od.f17519c) {
                        xVar = od.f17520d;
                        if (xVar == null) {
                            com.google.android.gms.common.api.internal.j0 j0Var = new com.google.android.gms.common.api.internal.j0(4);
                            try {
                                String[] list = context.getAssets().list("phenotype");
                                if (list != null) {
                                    for (String str : list) {
                                        if (str.endsWith("_package_metadata.binarypb")) {
                                            try {
                                                AssetManager assets = context.getAssets();
                                                StringBuilder sb2 = new StringBuilder(str.length() + 10);
                                                sb2.append("phenotype/");
                                                sb2.append(str);
                                                InputStream inputStreamOpen = assets.open(sb2.toString());
                                                try {
                                                    x0 x0Var = x0.f17779a;
                                                    int i4 = n0.f17470a;
                                                    od odVar = new od(context, pd.v(inputStreamOpen, x0.f17780b));
                                                    j0Var.o(odVar.f17522b, odVar);
                                                    if (inputStreamOpen != null) {
                                                        inputStreamOpen.close();
                                                    }
                                                } catch (Throwable th2) {
                                                    if (inputStreamOpen != null) {
                                                        try {
                                                            inputStreamOpen.close();
                                                        } catch (Throwable th3) {
                                                            th2.addSuppressed(th3);
                                                        }
                                                        break;
                                                    }
                                                    throw th2;
                                                }
                                            } catch (r1 e10) {
                                                StringBuilder sb3 = new StringBuilder(str.length() + 45);
                                                sb3.append("Unable to read Phenotype PackageMetadata for ");
                                                sb3.append(str);
                                                Log.e("PackageInfo", sb3.toString(), e10);
                                            }
                                        }
                                    }
                                }
                            } catch (IOException e11) {
                                Log.e("PackageInfo", "Unable to read Phenotype PackageMetadata from assets.", e11);
                            }
                            la.x xVarD = j0Var.d(true);
                            od.f17520d = xVarD;
                            xVar = xVarD;
                        }
                        break;
                    }
                }
                String str2 = (String) this.f17492c;
                if (xVar.containsKey(str2)) {
                    return;
                }
                StringBuilder sb4 = new StringBuilder(str2.length() + 173);
                sb4.append("Config package ");
                sb4.append(str2);
                sb4.append(" cannot use FILE backing without declarative registration. See go/phenotype-android-integration#phenotype for more information. This will lead to stale flags.");
                Log.e("FilePhenotypeFlags", sb4.toString());
                return;
            default:
                this.f17491b = null;
                this.f17492c = null;
                return;
        }
    }

    public /* synthetic */ nd(ib ibVar, String str) {
        this.f17491b = ibVar;
        this.f17492c = str;
    }
}
