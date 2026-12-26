package com.google.android.gms.internal.ads;

import android.util.Log;
import java.io.IOException;
import java.io.Writer;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class eo1 extends Writer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final StringBuilder f7688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CharSequence f7689c;

    public eo1(StringBuilder sb2) {
        this.f7687a = 0;
        this.f7689c = new do1();
        this.f7688b = sb2;
    }

    public void Q() {
        StringBuilder sb2 = this.f7688b;
        if (sb2.length() > 0) {
            Log.d((String) this.f7689c, sb2.toString());
            sb2.delete(0, sb2.length());
        }
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence) {
        switch (this.f7687a) {
            case 0:
                this.f7688b.append(charSequence);
                return this;
            default:
                return super.append(charSequence);
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.f7687a) {
            case 0:
                break;
            default:
                Q();
                break;
        }
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
        switch (this.f7687a) {
            case 0:
                break;
            default:
                Q();
                break;
        }
    }

    @Override // java.io.Writer
    public void write(int i4) throws IOException {
        switch (this.f7687a) {
            case 0:
                this.f7688b.append((char) i4);
                break;
            default:
                super.write(i4);
                break;
        }
    }

    @Override // java.io.Writer, java.lang.Appendable
    public /* bridge */ /* synthetic */ Appendable append(CharSequence charSequence) {
        switch (this.f7687a) {
            case 0:
                append(charSequence);
                return this;
            default:
                return super.append(charSequence);
        }
    }

    @Override // java.io.Writer
    public void write(String str, int i4, int i10) throws IOException {
        switch (this.f7687a) {
            case 0:
                Objects.requireNonNull(str);
                this.f7688b.append((CharSequence) str, i4, i10 + i4);
                break;
            default:
                super.write(str, i4, i10);
                break;
        }
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence, int i4, int i10) {
        switch (this.f7687a) {
            case 0:
                this.f7688b.append(charSequence, i4, i10);
                return this;
            default:
                return super.append(charSequence, i4, i10);
        }
    }

    public eo1() {
        this.f7687a = 1;
        this.f7688b = new StringBuilder(128);
        this.f7689c = "FragmentManager";
    }

    @Override // java.io.Writer, java.lang.Appendable
    public /* bridge */ /* synthetic */ Appendable append(CharSequence charSequence, int i4, int i10) {
        switch (this.f7687a) {
            case 0:
                append(charSequence, i4, i10);
                return this;
            default:
                return super.append(charSequence, i4, i10);
        }
    }

    @Override // java.io.Writer
    public final void write(char[] cArr, int i4, int i10) {
        switch (this.f7687a) {
            case 0:
                do1 do1Var = (do1) this.f7689c;
                do1Var.f7355a = cArr;
                do1Var.f7356b = null;
                this.f7688b.append((CharSequence) do1Var, i4, i10 + i4);
                break;
            default:
                for (int i11 = 0; i11 < i10; i11++) {
                    char c10 = cArr[i4 + i11];
                    if (c10 == '\n') {
                        Q();
                    } else {
                        this.f7688b.append(c10);
                    }
                }
                break;
        }
    }

    private final void I() {
    }

    private final void k() {
    }
}
