package ci;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.function.Supplier;
import java.util.zip.CRC32;
import yh.a0;
import yh.b0;
import yh.c0;
import yh.j;
import yh.o;
import yh.p;
import yh.q;
import yh.x;
import yh.y;
import yh.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5513a;

    public /* synthetic */ e(int i4) {
        this.f5513a = i4;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        int i4 = 0;
        int i10 = 1;
        switch (this.f5513a) {
            case 0:
                byte[] bArr = di.c.f20336a;
                return new byte[8192];
            case 1:
                return new byte[8192];
            case 2:
                return new char[8192];
            case 3:
                byte[] bArr2 = di.c.f20338c;
                Arrays.fill(bArr2, (byte) 0);
                return bArr2;
            case 4:
                return new LinkedHashSet();
            case 5:
                yh.b bVar = new yh.b();
                bVar.f36668d = "";
                bVar.f36670f = new CRC32();
                return bVar;
            case 6:
                return new c0();
            case 7:
                return new x();
            case 8:
                return new y(y.f36786e, i4);
            case 9:
                return new y(y.f36787f, i10);
            case 10:
                return new y(y.C, 2);
            case 11:
                return new z(z.f36789e);
            case 12:
                return new y(y.D, 3);
            case 13:
                return new o();
            case 14:
                return new a0();
            case 15:
                b0 b0Var = new b0();
                b0Var.f36674a = 1;
                BigInteger bigInteger = b0.f36673f;
                b0Var.f36675b = bigInteger;
                b0Var.f36676c = bigInteger;
                return b0Var;
            case 16:
                return new j();
            case 17:
                return new q();
            default:
                return new p();
        }
    }
}
