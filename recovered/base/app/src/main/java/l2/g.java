package l2;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f26509c = new g(17, f.f26507b);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f26510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f26511b;

    public g(int i4, float f10) {
        this.f26510a = f10;
        this.f26511b = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        float f10 = gVar.f26510a;
        float f11 = f.f26506a;
        return Float.compare(this.f26510a, f10) == 0 && this.f26511b == gVar.f26511b;
    }

    public final int hashCode() {
        float f10 = f.f26506a;
        return Integer.hashCode(this.f26511b) + (Float.hashCode(this.f26510a) * 31);
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb2 = new StringBuilder("LineHeightStyle(alignment=");
        float f10 = this.f26510a;
        if (f10 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            float f11 = f.f26506a;
            str = "LineHeightStyle.Alignment.Top";
        } else if (f10 == f.f26506a) {
            str = "LineHeightStyle.Alignment.Center";
        } else if (f10 == f.f26507b) {
            str = "LineHeightStyle.Alignment.Proportional";
        } else if (f10 == f.f26508c) {
            str = "LineHeightStyle.Alignment.Bottom";
        } else {
            str = "LineHeightStyle.Alignment(topPercentage = " + f10 + ')';
        }
        sb2.append((Object) str);
        sb2.append(", trim=");
        int i4 = this.f26511b;
        if (i4 == 1) {
            str2 = "LineHeightStyle.Trim.FirstLineTop";
        } else if (i4 == 16) {
            str2 = "LineHeightStyle.Trim.LastLineBottom";
        } else if (i4 == 17) {
            str2 = "LineHeightStyle.Trim.Both";
        } else {
            str2 = i4 == 0 ? "LineHeightStyle.Trim.None" : "Invalid";
        }
        sb2.append((Object) str2);
        sb2.append(')');
        return sb2.toString();
    }
}
