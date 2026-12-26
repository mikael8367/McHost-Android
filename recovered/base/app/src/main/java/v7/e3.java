package v7;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e3 extends x8.a {
    public static final Parcelable.Creator<e3> CREATOR = new i1(9);
    public final e3[] C;
    public final boolean D;
    public final boolean E;
    public boolean F;
    public final boolean G;
    public final boolean H;
    public final boolean I;
    public final boolean J;
    public final boolean K;
    public final boolean L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f34067c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f34068d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f34069e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f34070f;

    /* JADX WARN: Code duplicated, block: B:41:0x00d6  */
    public e3(Context context, p7.g[] gVarArr) {
        int i4;
        int i10;
        String string;
        int dimensionPixelSize;
        p7.g gVar = gVarArr[0];
        this.f34068d = false;
        int i11 = gVar.f29742a;
        int i12 = gVar.f29743b;
        boolean z2 = i11 == -3 && i12 == -4;
        this.E = z2;
        this.I = gVar.f29745d;
        boolean z8 = gVar.f29747f;
        this.J = z8;
        boolean z10 = gVar.f29749h;
        this.K = z10;
        this.L = gVar.f29746e;
        if (z2) {
            p7.g gVar2 = p7.g.j;
            this.f34069e = gVar2.f29742a;
            i12 = gVar2.f29743b;
            this.f34066b = i12;
        } else if (z8) {
            this.f34069e = i11;
            i12 = gVar.f29748g;
            this.f34066b = i12;
        } else if (z10) {
            this.f34069e = i11;
            i12 = gVar.f29750i;
            this.f34066b = i12;
        } else {
            this.f34069e = i11;
            this.f34066b = i12;
        }
        boolean z11 = this.f34069e == -1;
        boolean z12 = i12 == -2;
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        if (z11) {
            a8.f fVar = p.f34156g.f34157a;
            if (context.getResources().getConfiguration().orientation != 2) {
                dimensionPixelSize = displayMetrics.widthPixels;
                this.f34070f = dimensionPixelSize;
            } else {
                DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
                if (((int) (displayMetrics2.heightPixels / displayMetrics2.density)) < 600) {
                    DisplayMetrics displayMetrics3 = context.getResources().getDisplayMetrics();
                    WindowManager windowManager = (WindowManager) context.getSystemService("window");
                    if (windowManager != null) {
                        Display defaultDisplay = windowManager.getDefaultDisplay();
                        defaultDisplay.getRealMetrics(displayMetrics3);
                        int i13 = displayMetrics3.heightPixels;
                        int i14 = displayMetrics3.widthPixels;
                        defaultDisplay.getMetrics(displayMetrics3);
                        int i15 = displayMetrics3.heightPixels;
                        int i16 = displayMetrics3.widthPixels;
                        if (i15 == i13 && i16 == i14) {
                            int i17 = displayMetrics.widthPixels;
                            int identifier = context.getResources().getIdentifier("navigation_bar_width", "dimen", AndroidStaticDeviceInfoDataSource.PLATFORM_ANDROID);
                            dimensionPixelSize = i17 - (identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : 0);
                            this.f34070f = dimensionPixelSize;
                        } else {
                            dimensionPixelSize = displayMetrics.widthPixels;
                            this.f34070f = dimensionPixelSize;
                        }
                    } else {
                        dimensionPixelSize = displayMetrics.widthPixels;
                        this.f34070f = dimensionPixelSize;
                    }
                } else {
                    dimensionPixelSize = displayMetrics.widthPixels;
                    this.f34070f = dimensionPixelSize;
                }
            }
            double d10 = dimensionPixelSize / displayMetrics.density;
            i4 = (int) d10;
            if (d10 - ((double) i4) >= 0.01d) {
                i4++;
            }
        } else {
            i4 = this.f34069e;
            a8.f fVar2 = p.f34156g.f34157a;
            this.f34070f = a8.f.s(displayMetrics, i4);
        }
        if (z12) {
            int i18 = (int) (displayMetrics.heightPixels / displayMetrics.density);
            i10 = i18 <= 400 ? 32 : i18 <= 720 ? 50 : 90;
        } else {
            i10 = this.f34066b;
        }
        a8.f fVar3 = p.f34156g.f34157a;
        this.f34067c = a8.f.s(displayMetrics, i10);
        if (z11 || z12) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + s.f0.e(i4, 1) + 3);
            sb2.append(i4);
            sb2.append("x");
            sb2.append(i10);
            sb2.append("_as");
            this.f34065a = sb2.toString();
        } else {
            if (z8 || z10) {
                int i19 = this.f34069e;
                int i20 = this.f34066b;
                StringBuilder sb3 = new StringBuilder(String.valueOf(i20).length() + s.f0.e(i19, 1) + 3);
                sb3.append(i19);
                sb3.append("x");
                sb3.append(i20);
                sb3.append("_as");
                string = sb3.toString();
            } else if (z2) {
                string = "320x50_mb";
            } else {
                this.f34065a = gVar.f29744c;
            }
            this.f34065a = string;
        }
        int length = gVarArr.length;
        if (length > 1) {
            this.C = new e3[length];
            for (int i21 = 0; i21 < gVarArr.length; i21++) {
                this.C[i21] = new e3(context, gVarArr[i21]);
            }
        } else {
            this.C = null;
        }
        this.D = false;
        this.F = false;
    }

    public static e3 e() {
        return new e3("320x50_mb", 0, 0, false, 0, 0, null, true, false, false, false, false, false, false, false, false);
    }

    public static e3 f() {
        return new e3("interstitial_mb", 0, 0, false, 0, 0, null, false, false, false, false, true, false, false, false, false);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.D(parcel, 2, this.f34065a);
        cf.g1.J(parcel, 3, 4);
        parcel.writeInt(this.f34066b);
        cf.g1.J(parcel, 4, 4);
        parcel.writeInt(this.f34067c);
        cf.g1.J(parcel, 5, 4);
        parcel.writeInt(this.f34068d ? 1 : 0);
        cf.g1.J(parcel, 6, 4);
        parcel.writeInt(this.f34069e);
        cf.g1.J(parcel, 7, 4);
        parcel.writeInt(this.f34070f);
        cf.g1.G(parcel, 8, this.C, i4);
        cf.g1.J(parcel, 9, 4);
        parcel.writeInt(this.D ? 1 : 0);
        cf.g1.J(parcel, 10, 4);
        parcel.writeInt(this.E ? 1 : 0);
        boolean z2 = this.F;
        cf.g1.J(parcel, 11, 4);
        parcel.writeInt(z2 ? 1 : 0);
        cf.g1.J(parcel, 12, 4);
        parcel.writeInt(this.G ? 1 : 0);
        cf.g1.J(parcel, 13, 4);
        parcel.writeInt(this.H ? 1 : 0);
        cf.g1.J(parcel, 14, 4);
        parcel.writeInt(this.I ? 1 : 0);
        cf.g1.J(parcel, 15, 4);
        parcel.writeInt(this.J ? 1 : 0);
        cf.g1.J(parcel, 16, 4);
        parcel.writeInt(this.K ? 1 : 0);
        cf.g1.J(parcel, 17, 4);
        parcel.writeInt(this.L ? 1 : 0);
        cf.g1.L(parcel, iK);
    }

    public e3(String str, int i4, int i10, boolean z2, int i11, int i12, e3[] e3VarArr, boolean z8, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17) {
        this.f34065a = str;
        this.f34066b = i4;
        this.f34067c = i10;
        this.f34068d = z2;
        this.f34069e = i11;
        this.f34070f = i12;
        this.C = e3VarArr;
        this.D = z8;
        this.E = z10;
        this.F = z11;
        this.G = z12;
        this.H = z13;
        this.I = z14;
        this.J = z15;
        this.K = z16;
        this.L = z17;
    }

    public e3() {
        this("interstitial_mb", 0, 0, true, 0, 0, null, false, false, false, false, false, false, false, false, false);
    }

    public e3(Context context, p7.g gVar) {
        this(context, new p7.g[]{gVar});
    }
}
