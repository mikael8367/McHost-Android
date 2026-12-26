package af;

import cf.n5;
import com.unity3d.services.UnityAdsConstants;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s3 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f827b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f828c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f829d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f830e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s3(int i4, String str, long j, long j10, boolean z2, ag.c cVar) {
        super(2, cVar);
        this.f826a = i4;
        this.f827b = str;
        this.f828c = j;
        this.f829d = j10;
        this.f830e = z2;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new s3(this.f826a, this.f827b, this.f828c, this.f829d, this.f830e, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((s3) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws IOException {
        bg.a aVar = bg.a.f2840a;
        n5.y(obj);
        int i4 = this.f826a;
        if (1024 <= i4 && i4 < 65536) {
            String str = this.f827b;
            if (x8.b.g("[a-f0-9]{64}", "compile(...)", str, "input", str)) {
                Socket socket = new Socket();
                long j = this.f828c;
                long j10 = this.f829d;
                boolean z2 = this.f830e;
                try {
                    socket.setSoTimeout(UnityAdsConstants.RequestPolicy.RETRY_MAX_INTERVAL);
                    socket.connect(new InetSocketAddress("127.0.0.1", i4), 1500);
                    DataOutputStream dataOutputStream = new DataOutputStream(socket.getOutputStream());
                    dataOutputStream.writeInt(1);
                    byte[] bytes = str.getBytes(sg.a.f32173b);
                    kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
                    dataOutputStream.write(bytes);
                    dataOutputStream.writeLong(j);
                    dataOutputStream.writeLong(j10);
                    dataOutputStream.writeBoolean(z2);
                    dataOutputStream.flush();
                    DataInputStream dataInputStream = new DataInputStream(socket.getInputStream());
                    int i10 = dataInputStream.readInt();
                    if (1 > i10 || i10 >= 65537) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    byte[] bArr = new byte[i10];
                    dataInputStream.readFully(bArr);
                    JSONObject jSONObject = new JSONObject(new String(bArr, sg.a.f32172a));
                    if (jSONObject.getInt("protocol") != 1) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    int i11 = dataInputStream.readInt();
                    if (i11 < 0 || i11 >= 65) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    pg.g gVarL = cf.l3.L(0, i11);
                    ArrayList arrayList = new ArrayList(wf.n.T(gVarL, 10));
                    pg.f it = gVarL.iterator();
                    while (it.f29952c) {
                        it.nextInt();
                        int i12 = dataInputStream.readInt();
                        if (-1875000 > i12 || i12 >= 1875001) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        int i13 = dataInputStream.readInt();
                        if (-1875000 > i13 || i13 >= 1875001) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        long j11 = dataInputStream.readLong();
                        if (j11 <= 0) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        int i14 = dataInputStream.readInt();
                        if (1 > i14 || i14 >= 6145) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        byte[] bArr2 = new byte[i14];
                        dataInputStream.readFully(bArr2);
                        arrayList.add(new u3(j11, bArr2, i12, i13));
                    }
                    z2 z2Var = new z2(jSONObject, arrayList);
                    socket.close();
                    return z2Var;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        v6.a.e(socket, th2);
                        throw th3;
                    }
                }
            }
        }
        throw new IllegalArgumentException("Failed requirement.");
    }
}
