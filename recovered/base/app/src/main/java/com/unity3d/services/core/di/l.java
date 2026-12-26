package com.unity3d.services.core.di;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import cf.c1;
import cf.n5;
import com.fatfrog.mchost.R;
import dd.p;
import java.io.File;
import java.io.IOException;
import kf.h0;
import lf.x6;
import qf.b3;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f18893b;

    public /* synthetic */ l(Context context, int i4) {
        this.f18892a = i4;
        this.f18893b = context;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004d  */
    /* JADX WARN: Code duplicated, block: B:42:0x007a  */
    /* JADX WARN: Code duplicated, block: B:57:0x009e  */
    @Override // kg.a
    public final Object invoke() throws IOException {
        String str;
        Object objI;
        String str2;
        Object objI2;
        Object objI3;
        String str3;
        Object objI4;
        switch (this.f18892a) {
            case 0:
                return UnityAdsModule.glInfoDataStore$lambda$2(this.f18893b);
            case 1:
                return UnityAdsModule.webViewConfigurationDataStore$lambda$3(this.f18893b);
            case 2:
                File fileD = c1.d(this.f18893b, "firebaseSessions/sessionConfigsDataStore.data");
                p.c(fileD);
                return fileD;
            case 3:
                File fileD2 = c1.d(this.f18893b, "firebaseSessions/sessionDataStore.data");
                p.c(fileD2);
                return fileD2;
            case 4:
                Context context = this.f18893b;
                try {
                    context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/account/subscriptions?package=" + context.getPackageName())));
                    break;
                } catch (Throwable th2) {
                    n5.i(th2);
                }
                return r.f34459a;
            case 5:
                Context context2 = this.f18893b;
                try {
                    context2.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/account/subscriptions?package=" + context2.getPackageName())));
                    break;
                } catch (Throwable th3) {
                    n5.i(th3);
                }
                return r.f34459a;
            case 6:
                b3.a(this.f18893b);
                return r.f34459a;
            case 7:
                b3.a(this.f18893b);
                return r.f34459a;
            case 8:
                Context context3 = this.f18893b;
                Context context4 = qf.c.f30553c;
                if (context4 != null) {
                    try {
                        objI = context4.getString(R.string.t_3c7df40868);
                    } catch (Throwable th4) {
                        objI = n5.i(th4);
                    }
                    if (objI instanceof vf.h) {
                        objI = null;
                    }
                    str = (String) objI;
                    if (str == null) {
                        str = "McHost abuse report";
                    }
                    break;
                } else {
                    str = "McHost abuse report";
                }
                h0.A(context3, str);
                return r.f34459a;
            case 9:
                Context context5 = this.f18893b;
                Context context6 = qf.c.f30553c;
                if (context6 != null) {
                    try {
                        objI2 = context6.getString(R.string.t_d2dab06563);
                    } catch (Throwable th5) {
                        objI2 = n5.i(th5);
                    }
                    if (objI2 instanceof vf.h) {
                        objI2 = null;
                    }
                    str2 = (String) objI2;
                    if (str2 == null) {
                        str2 = "McHost account deletion request";
                    }
                    break;
                } else {
                    str2 = "McHost account deletion request";
                }
                h0.A(context5, str2);
                return r.f34459a;
            case 10:
                Context context7 = this.f18893b;
                try {
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://aka.ms/MinecraftEULA"));
                    intent.addCategory("android.intent.category.BROWSABLE");
                    context7.startActivity(intent);
                    objI3 = Boolean.TRUE;
                    break;
                } catch (Throwable th6) {
                    objI3 = n5.i(th6);
                }
                if (vf.i.b(objI3) != null) {
                    Context context8 = qf.c.f30553c;
                    if (context8 != null) {
                        try {
                            objI4 = context8.getString(R.string.t_7815334e52);
                        } catch (Throwable th7) {
                            objI4 = n5.i(th7);
                        }
                        if (objI4 instanceof vf.h) {
                            objI4 = null;
                        }
                        str3 = (String) objI4;
                        if (str3 == null) {
                            str3 = "No browser is available to open this download link.";
                        }
                    } else {
                        str3 = "No browser is available to open this download link.";
                    }
                    Toast.makeText(context7, str3, 1).show();
                    objI3 = Boolean.FALSE;
                    break;
                }
                return r.f34459a;
            default:
                x6.E(this.f18893b);
                return r.f34459a;
        }
    }
}
