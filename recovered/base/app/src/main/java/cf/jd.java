package cf;

import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class jd extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f4064b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jd(int i4, ag.c cVar, int i10) {
        super(i4, cVar);
        this.f4063a = i10;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f4063a) {
            case 0:
                jd jdVar = new jd(2, cVar, 0);
                jdVar.f4064b = obj;
                return jdVar;
            case 1:
                jd jdVar2 = new jd(2, cVar, 1);
                jdVar2.f4064b = obj;
                return jdVar2;
            case 2:
                jd jdVar3 = new jd(2, cVar, 2);
                jdVar3.f4064b = obj;
                return jdVar3;
            case 3:
                jd jdVar4 = new jd(2, cVar, 3);
                jdVar4.f4064b = obj;
                return jdVar4;
            case 4:
                jd jdVar5 = new jd(2, cVar, 4);
                jdVar5.f4064b = obj;
                return jdVar5;
            case 5:
                jd jdVar6 = new jd(2, cVar, 5);
                jdVar6.f4064b = obj;
                return jdVar6;
            case 6:
                jd jdVar7 = new jd(2, cVar, 6);
                jdVar7.f4064b = obj;
                return jdVar7;
            default:
                jd jdVar8 = new jd(2, cVar, 7);
                jdVar8.f4064b = obj;
                return jdVar8;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws IOException {
        switch (this.f4063a) {
            case 0:
                return ((jd) create((Response) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 1:
                jd jdVar = (jd) create((String) obj, (ag.c) obj2);
                vf.r rVar = vf.r.f34459a;
                jdVar.invokeSuspend(rVar);
                return rVar;
            case 2:
                return ((jd) create((xe.i) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 3:
                return ((jd) create((l0.j1) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 4:
                return ((jd) create((w3.y0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 5:
                return ((jd) create((xg.y0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 6:
                return ((jd) create((ze.h) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            default:
                return ((jd) create((ze.h) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
        }
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws IOException {
        switch (this.f4063a) {
            case 0:
                Response response = (Response) this.f4064b;
                bg.a aVar = bg.a.f2840a;
                n5.y(obj);
                ResponseBody responseBody = response.C;
                if (responseBody == null) {
                    throw new ad(zc.INVALID_API_RESPONSE, null);
                }
                InputStream inputStreamK = responseBody.k();
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr = new byte[8192];
                    while (true) {
                        ug.e0.o(getContext());
                        int i4 = inputStreamK.read(bArr);
                        if (i4 < 0) {
                            String string = byteArrayOutputStream.toString("UTF-8");
                            inputStreamK.close();
                            return string;
                        }
                        if (byteArrayOutputStream.size() + i4 > 4194304) {
                            throw new ad(zc.INVALID_API_RESPONSE, null);
                        }
                        byteArrayOutputStream.write(bArr, 0, i4);
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        v6.a.e(inputStreamK, th2);
                        throw th3;
                    }
                }
                break;
            case 1:
                bg.a aVar2 = bg.a.f2840a;
                n5.y(obj);
                Log.e("FirebaseSessions", "Error failed to fetch the remote configs: " + ((String) this.f4064b));
                return vf.r.f34459a;
            case 2:
                xe.i iVar = (xe.i) this.f4064b;
                bg.a aVar3 = bg.a.f2840a;
                n5.y(obj);
                return Boolean.valueOf(iVar != xe.i.f35980a);
            case 3:
                bg.a aVar4 = bg.a.f2840a;
                n5.y(obj);
                return Boolean.valueOf(((l0.j1) this.f4064b) == l0.j1.f26303a);
            case 4:
                bg.a aVar5 = bg.a.f2840a;
                n5.y(obj);
                return Boolean.valueOf(!(((w3.y0) this.f4064b) instanceof w3.h0));
            case 5:
                bg.a aVar6 = bg.a.f2840a;
                n5.y(obj);
                return Boolean.valueOf(((xg.y0) this.f4064b) != xg.y0.f36214a);
            case 6:
                ze.h hVar = (ze.h) this.f4064b;
                bg.a aVar7 = bg.a.f2840a;
                n5.y(obj);
                return hVar;
            default:
                ze.h hVar2 = (ze.h) this.f4064b;
                bg.a aVar8 = bg.a.f2840a;
                n5.y(obj);
                return hVar2;
        }
    }
}
