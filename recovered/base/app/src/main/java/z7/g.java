package z7;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.PointF;
import android.net.Uri;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import com.google.android.gms.internal.ads.cg0;
import com.google.android.gms.internal.ads.gg0;
import com.google.android.gms.internal.ads.jy;
import com.google.android.gms.internal.ads.ky;
import com.google.android.gms.internal.ads.r00;
import com.google.android.gms.internal.ads.tx0;
import com.google.android.gms.internal.ads.yl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
import x9.f2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f36999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final gg0 f37000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f37001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f37002d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f37003e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f37004f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f37006h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PointF f37007i;
    public PointF j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final tx0 f37008k;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f37005g = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final c f37009l = new c(this, 6);

    public g(Context context) {
        this.f36999a = context;
        this.f37006h = ViewConfiguration.get(context).getScaledTouchSlop();
        u7.k kVar = u7.k.C;
        kVar.f33325t.n();
        this.f37008k = (tx0) kVar.f33325t.f33376d;
        this.f37000b = kVar.f33320o.f37022g;
    }

    public static final int e(ArrayList arrayList, String str, boolean z2) {
        if (!z2) {
            return -1;
        }
        arrayList.add(str);
        return arrayList.size() - 1;
    }

    public final void a(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        int historySize = motionEvent.getHistorySize();
        int pointerCount = motionEvent.getPointerCount();
        if (actionMasked == 0) {
            this.f37005g = 0;
            this.f37007i = new PointF(motionEvent.getX(0), motionEvent.getY(0));
            return;
        }
        int i4 = this.f37005g;
        if (i4 == -1) {
            return;
        }
        c cVar = this.f37009l;
        tx0 tx0Var = this.f37008k;
        if (i4 == 0) {
            if (actionMasked == 5) {
                this.f37005g = 5;
                this.j = new PointF(motionEvent.getX(1), motionEvent.getY(1));
                tx0Var.postDelayed(cVar, ((Long) v7.r.f34166e.f34169c.a(yl.f15017h6)).longValue());
                return;
            }
            return;
        }
        if (i4 == 5) {
            if (pointerCount == 2) {
                if (actionMasked != 2) {
                    return;
                }
                boolean z2 = false;
                for (int i10 = 0; i10 < historySize; i10++) {
                    z2 |= !c(motionEvent.getHistoricalX(0, i10), motionEvent.getHistoricalY(0, i10), motionEvent.getHistoricalX(1, i10), motionEvent.getHistoricalY(1, i10));
                }
                if (c(motionEvent.getX(), motionEvent.getY(), motionEvent.getX(1), motionEvent.getY(1)) && !z2) {
                    return;
                }
            }
            this.f37005g = -1;
            tx0Var.removeCallbacks(cVar);
        }
    }

    public final void b() {
        String str;
        try {
            Context context = this.f36999a;
            if (!(context instanceof Activity)) {
                int i4 = z.f37050b;
                a8.m.e("Can not create dialog without Activity Context");
                return;
            }
            u7.k kVar = u7.k.C;
            j jVar = kVar.f33320o;
            synchronized (jVar.f37016a) {
                str = jVar.f37018c;
            }
            String str2 = "Creative preview (enabled)";
            if (true == TextUtils.isEmpty(str)) {
                str2 = "Creative preview";
            }
            String str3 = true != kVar.f33320o.h() ? "Troubleshooting" : "Troubleshooting (enabled)";
            ArrayList arrayList = new ArrayList();
            final int iE = e(arrayList, "Ad information", true);
            final int iE2 = e(arrayList, str2, true);
            final int iE3 = e(arrayList, str3, true);
            boolean zBooleanValue = ((Boolean) v7.r.f34166e.f34169c.a(yl.Ra)).booleanValue();
            final int iE4 = e(arrayList, "Open ad inspector", zBooleanValue);
            final int iE5 = e(arrayList, "Ad inspector settings", zBooleanValue);
            AlertDialog.Builder builderK = d0.k(context);
            builderK.setTitle("Select a debug mode").setItems((CharSequence[]) arrayList.toArray(new String[0]), new DialogInterface.OnClickListener() { // from class: z7.b
                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    g gVar = this.f36939a;
                    gg0 gg0Var = gVar.f37000b;
                    int i11 = 1;
                    if (i10 != iE) {
                        if (i10 == iE2) {
                            int i12 = z.f37050b;
                            a8.m.a("Debug mode [Creative Preview] selected.");
                            ky.f9963a.execute(new c(gVar, i11));
                            return;
                        }
                        if (i10 == iE3) {
                            int i13 = z.f37050b;
                            a8.m.a("Debug mode [Troubleshooting] selected.");
                            ky.f9963a.execute(new c(gVar, 2));
                            return;
                        }
                        boolean z2 = false;
                        Object[] objArr = 0;
                        if (i10 == iE4) {
                            jy jyVar = ky.f9968f;
                            jy jyVar2 = ky.f9963a;
                            if (gg0Var.f()) {
                                jyVar.execute(new c(gVar, 5));
                                return;
                            } else {
                                jyVar2.execute(new f2(8, gVar, jyVar, z2));
                                return;
                            }
                        }
                        if (i10 == iE5) {
                            jy jyVar3 = ky.f9968f;
                            jy jyVar4 = ky.f9963a;
                            if (gg0Var.f()) {
                                jyVar3.execute(new c(gVar, objArr == true ? 1 : 0));
                                return;
                            } else {
                                jyVar4.execute(new u8.j(12, gVar, jyVar3));
                                return;
                            }
                        }
                        return;
                    }
                    Context context2 = gVar.f36999a;
                    if (!(context2 instanceof Activity)) {
                        int i14 = z.f37050b;
                        a8.m.e("Can not create dialog without Activity Context");
                        return;
                    }
                    String str4 = gVar.f37001c;
                    String str5 = "No debug information";
                    if (!TextUtils.isEmpty(str4)) {
                        Uri uriBuild = new Uri.Builder().encodedQuery(str4.replaceAll("\\+", "%20")).build();
                        StringBuilder sb2 = new StringBuilder();
                        d0 d0Var = u7.k.C.f33309c;
                        HashMap mapO = d0.o(uriBuild);
                        for (String str6 : mapO.keySet()) {
                            sb2.append(str6);
                            sb2.append(" = ");
                            sb2.append((String) mapO.get(str6));
                            sb2.append("\n\n");
                        }
                        String strTrim = sb2.toString().trim();
                        if (!TextUtils.isEmpty(strTrim)) {
                            str5 = strTrim;
                        }
                    }
                    d0 d0Var2 = u7.k.C.f33309c;
                    AlertDialog.Builder builderK2 = d0.k(context2);
                    builderK2.setMessage(str5);
                    builderK2.setTitle("Ad Information");
                    builderK2.setPositiveButton("Share", new r00(i11, gVar, str5));
                    builderK2.setNegativeButton("Close", f.f36997a);
                    builderK2.create().show();
                }
            });
            builderK.create().show();
        } catch (WindowManager.BadTokenException e10) {
            z.l("", e10);
        }
    }

    public final boolean c(float f10, float f11, float f12, float f13) {
        float fAbs = Math.abs(this.f37007i.x - f10);
        int i4 = this.f37006h;
        return fAbs < ((float) i4) && Math.abs(this.f37007i.y - f11) < ((float) i4) && Math.abs(this.j.x - f12) < ((float) i4) && Math.abs(this.j.y - f13) < ((float) i4);
    }

    public final void d(Context context) {
        final int i4;
        ArrayList arrayList = new ArrayList();
        int iE = e(arrayList, "None", true);
        final int iE2 = e(arrayList, "Shake", true);
        final int iE3 = e(arrayList, "Flick", true);
        int iOrdinal = this.f37000b.f8287r.ordinal();
        if (iOrdinal != 1) {
            i4 = iOrdinal != 2 ? iE : iE3;
        } else {
            i4 = iE2;
        }
        d0 d0Var = u7.k.C.f33309c;
        AlertDialog.Builder builderK = d0.k(context);
        final AtomicInteger atomicInteger = new AtomicInteger(i4);
        builderK.setTitle("Setup gesture");
        builderK.setSingleChoiceItems((CharSequence[]) arrayList.toArray(new String[0]), i4, new d(atomicInteger, 0));
        builderK.setNegativeButton("Dismiss", new d(this, 1));
        builderK.setPositiveButton("Save", new DialogInterface.OnClickListener() { // from class: z7.e
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                g gVar = this.f36988a;
                gg0 gg0Var = gVar.f37000b;
                AtomicInteger atomicInteger2 = atomicInteger;
                if (atomicInteger2.get() != i4) {
                    if (atomicInteger2.get() == iE2) {
                        gg0Var.h(cg0.f6868b, true);
                    } else if (atomicInteger2.get() == iE3) {
                        gg0Var.h(cg0.f6869c, true);
                    } else {
                        gg0Var.h(cg0.f6867a, true);
                    }
                }
                gVar.b();
            }
        });
        builderK.setOnCancelListener(new g4.g(this, 1));
        builderK.create().show();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(100);
        sb2.append("{Dialog: ");
        sb2.append(this.f37001c);
        sb2.append(",DebugSignal: ");
        sb2.append(this.f37004f);
        sb2.append(",AFMA Version: ");
        sb2.append(this.f37003e);
        sb2.append(",Ad Unit ID: ");
        return l.c.n(sb2, this.f37002d, "}");
    }
}
