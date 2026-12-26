package o6;

import android.graphics.Bitmap;
import cf.j5;
import java.io.EOFException;
import kotlin.jvm.internal.m;
import okhttp3.Headers;
import okhttp3.Response;
import ph.a0;
import ph.b0;
import sg.k;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f28552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f28553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f28554c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f28555d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f28556e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Headers f28557f;

    public c(b0 b0Var) throws EOFException {
        vf.e eVar = vf.e.f34443b;
        this.f28552a = j5.y(eVar, new a(this));
        this.f28553b = j5.y(eVar, new b(this));
        this.f28554c = Long.parseLong(b0Var.A(Long.MAX_VALUE));
        this.f28555d = Long.parseLong(b0Var.A(Long.MAX_VALUE));
        this.f28556e = Integer.parseInt(b0Var.A(Long.MAX_VALUE)) > 0;
        int i4 = Integer.parseInt(b0Var.A(Long.MAX_VALUE));
        Headers.Builder builder = new Headers.Builder();
        for (int i10 = 0; i10 < i4; i10++) {
            String strA = b0Var.A(Long.MAX_VALUE);
            Bitmap.Config[] configArr = t6.e.f32838a;
            int iP0 = k.p0(strA, ':', 0, 6);
            if (iP0 == -1) {
                throw new IllegalArgumentException("Unexpected header: ".concat(strA).toString());
            }
            String strSubstring = strA.substring(0, iP0);
            m.e(strSubstring, "substring(...)");
            String string = k.V0(strSubstring).toString();
            String strSubstring2 = strA.substring(iP0 + 1);
            m.e(strSubstring2, "substring(...)");
            builder.c(string, strSubstring2);
        }
        this.f28557f = builder.d();
    }

    public final void a(a0 a0Var) {
        a0Var.I(this.f28554c);
        a0Var.writeByte(10);
        a0Var.I(this.f28555d);
        a0Var.writeByte(10);
        a0Var.I(this.f28556e ? 1L : 0L);
        a0Var.writeByte(10);
        Headers headers = this.f28557f;
        a0Var.I(headers.size());
        a0Var.writeByte(10);
        int size = headers.size();
        for (int i4 = 0; i4 < size; i4++) {
            a0Var.L(headers.d(i4));
            a0Var.L(": ");
            a0Var.L(headers.g(i4));
            a0Var.writeByte(10);
        }
    }

    public c(Response response) {
        vf.e eVar = vf.e.f34443b;
        this.f28552a = j5.y(eVar, new a(this));
        this.f28553b = j5.y(eVar, new b(this));
        this.f28554c = response.G;
        this.f28555d = response.H;
        this.f28556e = response.f29036e != null;
        this.f28557f = response.f29037f;
    }
}
