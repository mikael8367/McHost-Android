package ka;

import cf.jg;
import cf.th;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i implements Iterator {
    public int C;
    public final /* synthetic */ r8.i D;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f25517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f25518c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final jg f25519d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f25520e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25516a = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f25521f = 0;

    public i(r8.i iVar, com.google.android.gms.common.api.internal.m mVar, String str) {
        this.D = iVar;
        this.f25519d = (jg) mVar.f6021d;
        this.f25520e = mVar.f6019b;
        this.C = mVar.f6020c;
        this.f25518c = str;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        String string;
        jg jgVar;
        int i4 = this.f25516a;
        if (i4 == 4) {
            throw new IllegalStateException();
        }
        int iD = t.f.d(i4);
        if (iD == 0) {
            return true;
        }
        if (iD == 2) {
            return false;
        }
        this.f25516a = 4;
        int i10 = this.f25521f;
        while (true) {
            int length = this.f25521f;
            if (length == -1) {
                this.f25516a = 3;
                string = null;
                break;
            }
            b bVar = (b) this.D.f31512a;
            String str = this.f25518c;
            int length2 = str.length();
            th.n(length, length2);
            while (true) {
                if (length >= length2) {
                    length = -1;
                    break;
                }
                if (bVar.t(str.charAt(length))) {
                    break;
                }
                length++;
            }
            String str2 = this.f25518c;
            if (length == -1) {
                length = str2.length();
                this.f25521f = -1;
            } else {
                this.f25521f = length + 1;
            }
            int i11 = this.f25521f;
            if (i11 == i10) {
                int i12 = i11 + 1;
                this.f25521f = i12;
                if (i12 > str2.length()) {
                    this.f25521f = -1;
                }
            } else {
                while (true) {
                    jgVar = this.f25519d;
                    if (i10 >= length || !jgVar.t(str2.charAt(i10))) {
                        break;
                    }
                    i10++;
                }
                while (length > i10 && jgVar.t(str2.charAt(length - 1))) {
                    length--;
                }
                if (!this.f25520e || i10 != length) {
                    int i13 = this.C;
                    if (i13 == 1) {
                        length = str2.length();
                        this.f25521f = -1;
                        while (length > i10 && jgVar.t(str2.charAt(length - 1))) {
                            length--;
                        }
                    } else {
                        this.C = i13 - 1;
                    }
                    string = str2.subSequence(i10, length).toString();
                    break;
                }
                i10 = this.f25521f;
            }
        }
        this.f25517b = string;
        if (this.f25516a == 3) {
            return false;
        }
        this.f25516a = 1;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f25516a = 2;
        String str = this.f25517b;
        this.f25517b = null;
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
