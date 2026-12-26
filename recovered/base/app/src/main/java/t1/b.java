package t1;

import com.google.android.gms.internal.ads.qi;
import java.text.BreakIterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends qi {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static b f32515f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static b f32516g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static b f32517h;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f32518d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f32519e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i4) {
        super(8);
        this.f32518d = i4;
    }

    @Override // com.google.android.gms.internal.ads.qi
    public final int[] a(int i4) {
        int iG;
        switch (this.f32518d) {
            case 0:
                int length = e().length();
                if (length <= 0 || i4 >= length) {
                    return null;
                }
                if (i4 < 0) {
                    i4 = 0;
                }
                do {
                    BreakIterator breakIterator = (BreakIterator) this.f32519e;
                    if (breakIterator == null) {
                        kotlin.jvm.internal.m.l("impl");
                        throw null;
                    }
                    if (breakIterator.isBoundary(i4)) {
                        BreakIterator breakIterator2 = (BreakIterator) this.f32519e;
                        if (breakIterator2 == null) {
                            kotlin.jvm.internal.m.l("impl");
                            throw null;
                        }
                        int iFollowing = breakIterator2.following(i4);
                        if (iFollowing == -1) {
                            return null;
                        }
                        return b(i4, iFollowing);
                    }
                    BreakIterator breakIterator3 = (BreakIterator) this.f32519e;
                    if (breakIterator3 == null) {
                        kotlin.jvm.internal.m.l("impl");
                        throw null;
                    }
                    i4 = breakIterator3.following(i4);
                } while (i4 != -1);
                return null;
            case 1:
                if (e().length() <= 0 || i4 >= e().length()) {
                    return null;
                }
                if (i4 < 0) {
                    i4 = 0;
                }
                while (!v(i4) && (!v(i4) || (i4 != 0 && v(i4 - 1)))) {
                    BreakIterator breakIterator4 = (BreakIterator) this.f32519e;
                    if (breakIterator4 == null) {
                        kotlin.jvm.internal.m.l("impl");
                        throw null;
                    }
                    i4 = breakIterator4.following(i4);
                    if (i4 == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator5 = (BreakIterator) this.f32519e;
                if (breakIterator5 == null) {
                    kotlin.jvm.internal.m.l("impl");
                    throw null;
                }
                int iFollowing2 = breakIterator5.following(i4);
                if (iFollowing2 == -1 || !u(iFollowing2)) {
                    return null;
                }
                return b(i4, iFollowing2);
            default:
                if (e().length() <= 0 || i4 >= e().length()) {
                    return null;
                }
                l2.h hVar = l2.h.f26513b;
                if (i4 < 0) {
                    a2.y yVar = (a2.y) this.f32519e;
                    if (yVar == null) {
                        kotlin.jvm.internal.m.l("layoutResult");
                        throw null;
                    }
                    iG = yVar.g(0);
                } else {
                    a2.y yVar2 = (a2.y) this.f32519e;
                    if (yVar2 == null) {
                        kotlin.jvm.internal.m.l("layoutResult");
                        throw null;
                    }
                    int iG2 = yVar2.g(i4);
                    iG = s(iG2, hVar) == i4 ? iG2 : iG2 + 1;
                }
                a2.y yVar3 = (a2.y) this.f32519e;
                if (yVar3 == null) {
                    kotlin.jvm.internal.m.l("layoutResult");
                    throw null;
                }
                if (iG >= yVar3.f156b.f95f) {
                    return null;
                }
                return b(s(iG, hVar), s(iG, l2.h.f26512a) + 1);
        }
    }

    @Override // com.google.android.gms.internal.ads.qi
    public final int[] g(int i4) {
        int iG;
        switch (this.f32518d) {
            case 0:
                int length = e().length();
                if (length <= 0 || i4 <= 0) {
                    return null;
                }
                if (i4 > length) {
                    i4 = length;
                }
                do {
                    BreakIterator breakIterator = (BreakIterator) this.f32519e;
                    if (breakIterator == null) {
                        kotlin.jvm.internal.m.l("impl");
                        throw null;
                    }
                    if (breakIterator.isBoundary(i4)) {
                        BreakIterator breakIterator2 = (BreakIterator) this.f32519e;
                        if (breakIterator2 == null) {
                            kotlin.jvm.internal.m.l("impl");
                            throw null;
                        }
                        int iPreceding = breakIterator2.preceding(i4);
                        if (iPreceding == -1) {
                            return null;
                        }
                        return b(iPreceding, i4);
                    }
                    BreakIterator breakIterator3 = (BreakIterator) this.f32519e;
                    if (breakIterator3 == null) {
                        kotlin.jvm.internal.m.l("impl");
                        throw null;
                    }
                    i4 = breakIterator3.preceding(i4);
                } while (i4 != -1);
                return null;
            case 1:
                int length2 = e().length();
                if (length2 <= 0 || i4 <= 0) {
                    return null;
                }
                if (i4 > length2) {
                    i4 = length2;
                }
                while (i4 > 0 && !v(i4 - 1) && !u(i4)) {
                    BreakIterator breakIterator4 = (BreakIterator) this.f32519e;
                    if (breakIterator4 == null) {
                        kotlin.jvm.internal.m.l("impl");
                        throw null;
                    }
                    i4 = breakIterator4.preceding(i4);
                    if (i4 == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator5 = (BreakIterator) this.f32519e;
                if (breakIterator5 == null) {
                    kotlin.jvm.internal.m.l("impl");
                    throw null;
                }
                int iPreceding2 = breakIterator5.preceding(i4);
                if (iPreceding2 == -1 || !v(iPreceding2)) {
                    return null;
                }
                if (iPreceding2 == 0 || !v(iPreceding2 - 1)) {
                    return b(iPreceding2, i4);
                }
                return null;
            default:
                if (e().length() <= 0 || i4 <= 0) {
                    return null;
                }
                int length3 = e().length();
                l2.h hVar = l2.h.f26512a;
                if (i4 > length3) {
                    a2.y yVar = (a2.y) this.f32519e;
                    if (yVar == null) {
                        kotlin.jvm.internal.m.l("layoutResult");
                        throw null;
                    }
                    iG = yVar.g(e().length());
                } else {
                    a2.y yVar2 = (a2.y) this.f32519e;
                    if (yVar2 == null) {
                        kotlin.jvm.internal.m.l("layoutResult");
                        throw null;
                    }
                    int iG2 = yVar2.g(i4);
                    iG = s(iG2, hVar) + 1 == i4 ? iG2 : iG2 - 1;
                }
                if (iG < 0) {
                    return null;
                }
                return b(s(iG, l2.h.f26513b), s(iG, hVar) + 1);
        }
    }

    public int s(int i4, l2.h hVar) {
        a2.y yVar = (a2.y) this.f32519e;
        if (yVar == null) {
            kotlin.jvm.internal.m.l("layoutResult");
            throw null;
        }
        int iK = yVar.k(i4);
        a2.y yVar2 = (a2.y) this.f32519e;
        if (yVar2 == null) {
            kotlin.jvm.internal.m.l("layoutResult");
            throw null;
        }
        if (hVar != yVar2.n(iK)) {
            a2.y yVar3 = (a2.y) this.f32519e;
            if (yVar3 != null) {
                return yVar3.k(i4);
            }
            kotlin.jvm.internal.m.l("layoutResult");
            throw null;
        }
        a2.y yVar4 = (a2.y) this.f32519e;
        if (yVar4 != null) {
            return yVar4.f(i4, false) - 1;
        }
        kotlin.jvm.internal.m.l("layoutResult");
        throw null;
    }

    public void t(String str) {
        switch (this.f32518d) {
            case 0:
                this.f12057b = str;
                BreakIterator breakIterator = (BreakIterator) this.f32519e;
                if (breakIterator != null) {
                    breakIterator.setText(str);
                    return;
                } else {
                    kotlin.jvm.internal.m.l("impl");
                    throw null;
                }
            default:
                this.f12057b = str;
                BreakIterator breakIterator2 = (BreakIterator) this.f32519e;
                if (breakIterator2 != null) {
                    breakIterator2.setText(str);
                    return;
                } else {
                    kotlin.jvm.internal.m.l("impl");
                    throw null;
                }
        }
    }

    public boolean u(int i4) {
        if (i4 <= 0 || !v(i4 - 1)) {
            return false;
        }
        return i4 == e().length() || !v(i4);
    }

    public boolean v(int i4) {
        if (i4 < 0 || i4 >= e().length()) {
            return false;
        }
        return Character.isLetterOrDigit(e().codePointAt(i4));
    }
}
