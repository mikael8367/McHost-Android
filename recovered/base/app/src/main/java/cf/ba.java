package cf;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedHashSet;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ba extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f3298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ wa f3299c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ba(wa waVar, ag.c cVar, int i4) {
        super(2, cVar);
        this.f3297a = i4;
        this.f3299c = waVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f3297a) {
            case 0:
                ba baVar = new ba(this.f3299c, cVar, 0);
                baVar.f3298b = obj;
                return baVar;
            default:
                ba baVar2 = new ba(this.f3299c, cVar, 1);
                baVar2.f3298b = obj;
                return baVar2;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f3297a) {
            case 0:
                return ((ba) create((Response) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            default:
                return ((ba) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.util.Collection, java.util.LinkedHashSet] */
    /* JADX WARN: Type inference failed for: r0v9, types: [vf.h] */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws IOException {
        ?? I;
        switch (this.f3297a) {
            case 0:
                Response response = (Response) this.f3298b;
                bg.a aVar = bg.a.f2840a;
                n5.y(obj);
                ResponseBody responseBody = response.C;
                if (responseBody == null) {
                    throw new be("Empty Modrinth response.", null);
                }
                InputStream inputStreamK = responseBody.k();
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i4 = inputStreamK.read(bArr);
                        if (i4 < 0) {
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            kotlin.jvm.internal.m.e(byteArray, "toByteArray(...)");
                            String str = new String(byteArray, sg.a.f32172a);
                            inputStreamK.close();
                            return str;
                        }
                        if (byteArrayOutputStream.size() + i4 > 8388608) {
                            throw new be("Modrinth response is too large.", null);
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
            default:
                bg.a aVar2 = bg.a.f2840a;
                n5.y(obj);
                try {
                    xf.g gVar = ((gi) this.f3299c.f5183h.getValue()).f3824a;
                    I = new LinkedHashSet();
                    Object it = gVar.iterator();
                    while (((c4.c) it).hasNext()) {
                        I.add(((fi) ((xf.c) it).next()).f3721d);
                    }
                } catch (Throwable th4) {
                    I = n5.i(th4);
                }
                return I instanceof vf.h ? wf.v.f35062a : I;
        }
    }
}
