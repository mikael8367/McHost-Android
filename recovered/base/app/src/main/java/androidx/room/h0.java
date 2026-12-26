package androidx.room;

import af.k2;
import android.os.Looper;
import cf.th;
import com.unity3d.services.UnityAdsConstants;
import df.n1;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ug.b2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h0 extends kotlin.jvm.internal.k implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1624a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h0(int i4, Object obj, Class cls, String str, String str2, int i10, int i11) {
        super(i4, i10, cls, obj, str, str2);
        this.f1624a = i11;
    }

    @Override // kg.a
    public final Object invoke() throws Exception {
        int i4 = this.f1624a;
        int i10 = 0;
        ag.c cVar = null;
        vf.r rVar = vf.r.f34459a;
        switch (i4) {
            case 0:
                m0.access$onClosed((m0) this.receiver);
                return rVar;
            case 1:
                ((d.a0) this.receiver).e();
                return rVar;
            case 2:
                ((d.a0) this.receiver).e();
                return rVar;
            case 3:
                ((df.f) this.receiver).getClass();
                ArrayList arrayList = new ArrayList();
                DatagramSocket datagramSocket = new DatagramSocket();
                try {
                    datagramSocket.setSoTimeout(UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE);
                    InetAddress byName = InetAddress.getByName("239.255.255.250");
                    Iterator it = df.v.f20225f.iterator();
                    while (it.hasNext()) {
                        byte[] bytes = ("M-SEARCH * HTTP/1.1\r\nHOST: 239.255.255.250:1900\r\nMAN: \"ssdp:discover\"\r\nMX: 2\r\nST: " + ((String) it.next()) + "\r\n\r\n").getBytes(sg.a.f32172a);
                        kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
                        datagramSocket.send(new DatagramPacket(bytes, bytes.length, byName, 1900));
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis() + 3500;
                    byte[] bArr = new byte[8192];
                    while (System.currentTimeMillis() < jCurrentTimeMillis) {
                        try {
                            DatagramPacket datagramPacket = new DatagramPacket(bArr, 8192);
                            datagramSocket.receive(datagramPacket);
                            df.f fVar = df.v.f20223d;
                            byte[] data = datagramPacket.getData();
                            kotlin.jvm.internal.m.e(data, "getData(...)");
                            df.r rVarB = df.f.b(new String(data, 0, datagramPacket.getLength(), sg.a.f32172a));
                            if (rVarB != null) {
                                arrayList.add(rVarB);
                            }
                        } catch (SocketTimeoutException | Exception unused) {
                        }
                    }
                    datagramSocket.close();
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    int i11 = 0;
                    while (i11 < size) {
                        Object obj = arrayList.get(i11);
                        i11++;
                        df.r rVar2 = (df.r) obj;
                        List<String> listF = th.F("InternetGatewayDevice", "WANIPConnection", "WANPPPConnection", "WANConnectionDevice");
                        if (!listF.isEmpty()) {
                            for (String str : listF) {
                                if (sg.k.e0(rVar2.f20141b, str, true) || sg.k.e0(rVar2.f20142c, str, true)) {
                                    arrayList2.add(obj);
                                }
                                break;
                            }
                        }
                    }
                    ArrayList arrayList3 = new ArrayList(wf.n.T(arrayList2, 10));
                    int size2 = arrayList2.size();
                    int i12 = 0;
                    while (i12 < size2) {
                        Object obj2 = arrayList2.get(i12);
                        i12++;
                        arrayList3.add(((df.r) obj2).f20140a);
                    }
                    ArrayList arrayList4 = new ArrayList(wf.n.T(arrayList, 10));
                    int size3 = arrayList.size();
                    while (i10 < size3) {
                        Object obj3 = arrayList.get(i10);
                        i10++;
                        arrayList4.add(((df.r) obj3).f20140a);
                    }
                    return wf.m.f0(wf.m.A0(arrayList4, arrayList3));
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        v6.a.e(datagramSocket, th2);
                        throw th3;
                    }
                }
            case 4:
                f0.w0 w0Var = (f0.w0) this.receiver;
                w0Var.b();
                w0Var.h();
                return rVar;
            case 5:
                ((ib.c) this.receiver).getClass();
                String name = Thread.currentThread().getName();
                kotlin.jvm.internal.m.e(name, "<get-threadName>(...)");
                return Boolean.valueOf(sg.k.e0(name, "Firebase Background Thread #", false));
            case 6:
                ((ib.c) this.receiver).getClass();
                String name2 = Thread.currentThread().getName();
                kotlin.jvm.internal.m.e(name2, "<get-threadName>(...)");
                return Boolean.valueOf(sg.k.e0(name2, "Firebase Blocking Thread #", false));
            case 7:
                ((ib.c) this.receiver).getClass();
                return Boolean.valueOf(!Looper.getMainLooper().isCurrentThread());
            case 8:
                gf.u uVar = (gf.u) this.receiver;
                gf.m mVar = (gf.m) uVar.f22773c.getValue();
                b2 b2Var = uVar.f22777g;
                if (b2Var != null) {
                    b2Var.cancel(null);
                }
                uVar.f22777g = ug.e0.D(androidx.lifecycle.t0.j(uVar), null, null, new gf.p(uVar, mVar, cVar, 2), 3);
                return rVar;
            case 9:
                b2 b2Var2 = ((gf.u) this.receiver).f22779i;
                if (b2Var2 != null) {
                    b2Var2.cancel(null);
                }
                return rVar;
            case 10:
                gf.u uVar2 = (gf.u) this.receiver;
                b2 b2Var3 = uVar2.f22776f;
                if (b2Var3 == null || !b2Var3.isActive()) {
                    uVar2.f22776f = ug.e0.D(androidx.lifecycle.t0.j(uVar2), null, null, new k2(uVar2, ((gf.m) uVar2.f22773c.getValue()).f22630a, cVar, 27), 3);
                }
                return rVar;
            case 11:
                ((gf.u) this.receiver).c();
                return rVar;
            case 12:
                ((gf.u) this.receiver).c();
                return rVar;
            case 13:
                ((gf.u) this.receiver).c();
                return rVar;
            default:
                ((gf.u) this.receiver).i(new n1(20));
                return rVar;
        }
    }
}
