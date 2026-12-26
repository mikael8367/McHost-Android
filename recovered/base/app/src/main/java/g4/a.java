package g4;

import android.util.Log;
import com.google.android.gms.internal.ads.eo1;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a implements a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f21898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f21899b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f21900c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f21901d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f21902e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f21903f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f21904g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f21905h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f21906i;
    public CharSequence j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f21907k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public CharSequence f21908l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList f21909m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ArrayList f21910n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f21911o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final c0 f21912p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f21913q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f21914r;

    public a(c0 c0Var) {
        c0Var.D();
        o oVar = c0Var.f21943t;
        if (oVar != null) {
            oVar.f22037f.getClassLoader();
        }
        this.f21898a = new ArrayList();
        this.f21911o = false;
        this.f21914r = -1;
        this.f21912p = c0Var;
    }

    @Override // g4.a0
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (c0.G(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f21904g) {
            return true;
        }
        c0 c0Var = this.f21912p;
        if (c0Var.f21928d == null) {
            c0Var.f21928d = new ArrayList();
        }
        c0Var.f21928d.add(this);
        return true;
    }

    public final void b(j0 j0Var) {
        this.f21898a.add(j0Var);
        j0Var.f22000d = this.f21899b;
        j0Var.f22001e = this.f21900c;
        j0Var.f22002f = this.f21901d;
        j0Var.f22003g = this.f21902e;
    }

    public final void c(int i4) {
        if (this.f21904g) {
            if (c0.G(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i4);
            }
            ArrayList arrayList = this.f21898a;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                j0 j0Var = (j0) arrayList.get(i10);
                m mVar = j0Var.f21998b;
                if (mVar != null) {
                    mVar.M += i4;
                    if (c0.G(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + j0Var.f21998b + " to " + j0Var.f21998b.M);
                    }
                }
            }
        }
    }

    public final int d(boolean z2) {
        if (this.f21913q) {
            throw new IllegalStateException("commit already called");
        }
        if (c0.G(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new eo1());
            f("  ", printWriter, true);
            printWriter.close();
        }
        this.f21913q = true;
        boolean z8 = this.f21904g;
        c0 c0Var = this.f21912p;
        if (z8) {
            this.f21914r = c0Var.f21933i.getAndIncrement();
        } else {
            this.f21914r = -1;
        }
        c0Var.w(this, z2);
        return this.f21914r;
    }

    public final void e(int i4, m mVar, String str) {
        String str2 = mVar.f22028f0;
        if (str2 != null) {
            h4.c.c(mVar, str2);
        }
        Class<?> cls = mVar.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = mVar.T;
            if (str3 != null && !str.equals(str3)) {
                StringBuilder sb2 = new StringBuilder("Can't change tag of fragment ");
                sb2.append(mVar);
                sb2.append(": was ");
                throw new IllegalStateException(a4.a.j(sb2, mVar.T, " now ", str));
            }
            mVar.T = str;
        }
        if (i4 != 0) {
            if (i4 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + mVar + " with tag " + str + " to container view with no id");
            }
            int i10 = mVar.R;
            if (i10 != 0 && i10 != i4) {
                throw new IllegalStateException("Can't change container ID of fragment " + mVar + ": was " + mVar.R + " now " + i4);
            }
            mVar.R = i4;
            mVar.S = i4;
        }
        b(new j0(1, mVar));
        mVar.N = this.f21912p;
    }

    public final void f(String str, PrintWriter printWriter, boolean z2) {
        String str2;
        if (z2) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f21905h);
            printWriter.print(" mIndex=");
            printWriter.print(this.f21914r);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f21913q);
            if (this.f21903f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f21903f));
            }
            if (this.f21899b != 0 || this.f21900c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f21899b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f21900c));
            }
            if (this.f21901d != 0 || this.f21902e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f21901d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f21902e));
            }
            if (this.f21906i != 0 || this.j != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f21906i));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.j);
            }
            if (this.f21907k != 0 || this.f21908l != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f21907k));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f21908l);
            }
        }
        ArrayList arrayList = this.f21898a;
        if (arrayList.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            j0 j0Var = (j0) arrayList.get(i4);
            switch (j0Var.f21997a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + j0Var.f21997a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i4);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(j0Var.f21998b);
            if (z2) {
                if (j0Var.f22000d != 0 || j0Var.f22001e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(j0Var.f22000d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(j0Var.f22001e));
                }
                if (j0Var.f22002f != 0 || j0Var.f22003g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(j0Var.f22002f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(j0Var.f22003g));
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("BackStackEntry{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f21914r >= 0) {
            sb2.append(" #");
            sb2.append(this.f21914r);
        }
        if (this.f21905h != null) {
            sb2.append(" ");
            sb2.append(this.f21905h);
        }
        sb2.append("}");
        return sb2.toString();
    }
}
