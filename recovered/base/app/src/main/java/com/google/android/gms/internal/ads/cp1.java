package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class cp1 implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final fp1 f6963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public fp1 f6964b;

    public cp1(fp1 fp1Var) {
        this.f6963a = fp1Var;
        if (fp1Var.h()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f6964b = fp1Var.o();
    }

    public static void g(int i4, List list) {
        int size = list.size() - i4;
        String strA = x8.b.a(new StringBuilder(String.valueOf(size).length() + 26), "Element at index ", size, " is null.");
        int size2 = list.size();
        while (true) {
            size2--;
            if (size2 < i4) {
                throw new NullPointerException(strA);
            }
            list.remove(size2);
        }
    }

    public final void b(byte[] bArr, yo1 yo1Var) throws qp1 {
        int length = bArr.length;
        c();
        try {
            dq1.f7363b.a(this.f6964b.getClass()).d(this.f6964b, bArr, 0, length, new ko1(yo1Var));
        } catch (qp1 e10) {
            throw e10;
        } catch (IOException e11) {
            throw new RuntimeException("Reading from byte array should not throw IOException.", e11);
        } catch (IndexOutOfBoundsException unused) {
            throw new qp1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    public final void c() {
        if (this.f6964b.h()) {
            return;
        }
        fp1 fp1VarO = this.f6963a.o();
        dq1.f7363b.a(fp1VarO.getClass()).b(fp1VarO, this.f6964b);
        this.f6964b = fp1VarO;
    }

    public final Object clone() {
        cp1 cp1Var = (cp1) this.f6963a.v(5, null);
        cp1Var.f6964b = d();
        return cp1Var;
    }

    public final fp1 d() {
        if (!this.f6964b.h()) {
            return this.f6964b;
        }
        fp1 fp1Var = this.f6964b;
        fp1Var.getClass();
        dq1.f7363b.a(fp1Var.getClass()).a(fp1Var);
        fp1Var.i();
        return this.f6964b;
    }

    public final fp1 e() {
        fp1 fp1VarD = d();
        fp1VarD.getClass();
        if (fp1.w(fp1VarD, true)) {
            return fp1VarD;
        }
        throw new pq1();
    }

    public final cp1 f(fp1 fp1Var) {
        fp1 fp1Var2 = this.f6963a;
        if (fp1Var != null && !fp1Var2.getClass().isInstance(fp1Var)) {
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
        if (fp1Var2.equals(fp1Var)) {
            return this;
        }
        c();
        fp1 fp1Var3 = this.f6964b;
        dq1.f7363b.a(fp1Var3.getClass()).b(fp1Var3, fp1Var);
        return this;
    }
}
