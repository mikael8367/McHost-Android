package androidx.datastore.preferences.protobuf;

import com.google.android.gms.internal.consent_sdk.j5;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1276a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1277b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1278c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1279d;

    public d(j5 j5Var) {
        this.f1279d = j5Var;
        this.f1278c = j5Var.d();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f1276a) {
            case 0:
                return this.f1277b < this.f1278c;
            case 1:
                return this.f1277b < this.f1278c;
            case 2:
                return this.f1277b < this.f1278c;
            case 3:
                return this.f1277b < this.f1278c;
            case 4:
                return this.f1277b < this.f1278c;
            default:
                return this.f1277b < this.f1278c;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f1276a) {
            case 0:
                int i4 = this.f1277b;
                if (i4 >= this.f1278c) {
                    throw new NoSuchElementException();
                }
                this.f1277b = i4 + 1;
                return Byte.valueOf(((g) this.f1279d).g(i4));
            case 1:
                int i10 = this.f1277b;
                if (i10 >= this.f1278c) {
                    throw new NoSuchElementException();
                }
                this.f1277b = i10 + 1;
                return Byte.valueOf(((j5) this.f1279d).b(i10));
            case 2:
                int i11 = this.f1277b;
                if (i11 >= this.f1278c) {
                    throw new NoSuchElementException();
                }
                this.f1277b = i11 + 1;
                return Byte.valueOf(((com.google.android.gms.internal.p000firebaseauthapi.f1) this.f1279d).a(i11));
            case 3:
                int i12 = this.f1277b;
                if (i12 >= this.f1278c) {
                    throw new NoSuchElementException();
                }
                this.f1277b = i12 + 1;
                return Byte.valueOf(((com.google.android.gms.internal.measurement.r0) this.f1279d).a(i12));
            case 4:
                int i13 = this.f1277b;
                if (i13 >= this.f1278c) {
                    throw new NoSuchElementException();
                }
                this.f1277b = i13 + 1;
                return Byte.valueOf(((com.google.android.gms.internal.play_billing.s1) this.f1279d).b(i13));
            default:
                int i14 = this.f1277b;
                if (i14 >= this.f1278c) {
                    throw new NoSuchElementException();
                }
                this.f1277b = i14 + 1;
                return Byte.valueOf(((q9.j0) this.f1279d).b(i14));
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f1276a) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            case 3:
                throw new UnsupportedOperationException();
            case 4:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public d(com.google.android.gms.internal.p000firebaseauthapi.f1 f1Var) {
        this.f1279d = f1Var;
        this.f1278c = f1Var.b();
    }

    public d(com.google.android.gms.internal.measurement.r0 r0Var) {
        this.f1279d = r0Var;
        this.f1278c = r0Var.b();
    }

    public d(com.google.android.gms.internal.play_billing.s1 s1Var) {
        this.f1279d = s1Var;
        this.f1278c = s1Var.e();
    }

    public d(q9.j0 j0Var) {
        this.f1279d = j0Var;
        this.f1278c = j0Var.e();
    }

    public d(g gVar) {
        this.f1279d = gVar;
        this.f1278c = gVar.size();
    }
}
