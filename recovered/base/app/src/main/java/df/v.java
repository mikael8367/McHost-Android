package df;

import android.content.Context;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import cf.n5;
import cf.oj;
import cf.th;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class v {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f20223d = new f();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final List f20224e = th.F("urn:schemas-upnp-org:service:WANIPConnection:2", "urn:schemas-upnp-org:service:WANIPConnection:1", "urn:schemas-upnp-org:service:WANPPPConnection:1");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final List f20225f = th.F("urn:schemas-upnp-org:device:InternetGatewayDevice:2", "urn:schemas-upnp-org:device:InternetGatewayDevice:1", "urn:schemas-upnp-org:service:WANIPConnection:2", "urn:schemas-upnp-org:service:WANIPConnection:1", "urn:schemas-upnp-org:service:WANPPPConnection:1", "upnp:rootdevice", "ssdp:all");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final sg.i f20226g = new sg.i(wf.l.W(new sg.j[]{sg.j.DOT_MATCHES_ALL, sg.j.IGNORE_CASE}));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f20227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kg.a f20228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kg.c f20229c;

    public v(OkHttpClient client, kg.c cVar, int i4) {
        q qVar = q.f20117a;
        androidx.room.h0 h0Var = new androidx.room.h0(0, f20223d, f.class, "discoverLocations", "discoverLocations()Ljava/util/List;", 0, 3);
        cVar = (i4 & 8) != 0 ? new oj(9) : cVar;
        kotlin.jvm.internal.m.f(client, "client");
        this.f20227a = qVar;
        this.f20228b = h0Var;
        this.f20229c = cVar;
    }

    public static final String a(v vVar, Context context) {
        WifiInfo connectionInfo;
        int ipAddress;
        String strG = qf.t.g(true);
        if (strG != null) {
            return strG;
        }
        Object systemService = context.getApplicationContext().getSystemService("wifi");
        WifiManager wifiManager = systemService instanceof WifiManager ? (WifiManager) systemService : null;
        if (wifiManager == null || (connectionInfo = wifiManager.getConnectionInfo()) == null || (ipAddress = connectionInfo.getIpAddress()) == 0) {
            return null;
        }
        return wf.m.s0(th.F(Integer.valueOf(ipAddress & 255), Integer.valueOf((ipAddress >> 8) & 255), Integer.valueOf((ipAddress >> 16) & 255), Integer.valueOf((ipAddress >> 24) & 255)), ".", null, null, null, 62);
    }

    public static final k c(p pVar, n nVar, g gVar, String str, int i4) {
        String str2 = pVar.f20100b + ':' + nVar.f20050a;
        int i10 = nVar.f20050a;
        return new k(new m(str2, i10, i10, gVar.f19873a, gVar.f19874b, nVar.f20051b, str, i4, gVar.f19875c));
    }

    public final d b(String str, String str2, int i4, int i10, String str3, String str4, int i11) {
        StringBuilder sb2 = new StringBuilder("\n            <NewRemoteHost></NewRemoteHost>\n            <NewExternalPort>");
        sb2.append(i4);
        sb2.append("</NewExternalPort>\n            <NewProtocol>");
        sb2.append(str3);
        sb2.append("</NewProtocol>\n            <NewInternalPort>");
        l.c.u(sb2, i10, "</NewInternalPort>\n            <NewInternalClient>", str4, "</NewInternalClient>\n            <NewEnabled>1</NewEnabled>\n            <NewPortMappingDescription>McHost Server</NewPortMappingDescription>\n            <NewLeaseDuration>");
        sb2.append(i11);
        sb2.append("</NewLeaseDuration>\n        ");
        o oVarH = h(str, str2, "AddPortMapping", sg.l.I(sb2.toString()));
        int i12 = oVarH.f20072a;
        if (200 <= i12 && i12 < 300) {
            return new d(true, null);
        }
        String body = oVarH.f20073b;
        kotlin.jvm.internal.m.f(body, "body");
        String strD = f.d(body, "errorCode");
        return new d(false, strD != null ? sg.r.a0(strD) : null);
    }

    public final void d(String str, String str2, int i4, String str3) {
        h(str, str2, "DeletePortMapping", sg.l.I("\n            <NewRemoteHost></NewRemoteHost>\n            <NewExternalPort>" + i4 + "</NewExternalPort>\n            <NewProtocol>" + str3 + "</NewProtocol>\n        "));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(m mVar, cg.c cVar) {
        s sVar;
        if (cVar instanceof s) {
            sVar = (s) cVar;
            int i4 = sVar.f20162c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                sVar.f20162c = i4 - Integer.MIN_VALUE;
            } else {
                sVar = new s(this, cVar);
            }
        } else {
            sVar = new s(this, cVar);
        }
        Object objP = sVar.f20160a;
        bg.a aVar = bg.a.f2840a;
        int i10 = sVar.f20162c;
        if (i10 == 0) {
            n5.y(objP);
            bh.e eVar = ug.p0.f33590a;
            bh.d dVar = bh.d.f2868b;
            t tVar = new t(this, mVar, null, 0);
            sVar.f20162c = 1;
            objP = ug.e0.P(dVar, tVar, sVar);
            if (objP == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(objP);
        }
        return ((vf.i) objP).f34448a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ArrayList f(String str, List list) {
        a.a hVar;
        Object objI;
        String str2;
        Object objI2;
        Iterator it;
        Object objI3;
        String str3;
        String str4;
        int i4;
        ArrayList arrayList;
        String str5;
        int i10;
        Object objC;
        int i11;
        String str6;
        ArrayList arrayList2;
        String string;
        v vVar = this;
        List list2 = (List) vVar.f20228b.invoke();
        String str7 = ").";
        int i12 = 0;
        String str8 = null;
        if (!list2.isEmpty()) {
            Iterator it2 = list2.iterator();
            String strO = "This router does not expose a supported UPnP port forwarding service.";
            loop2: while (true) {
                if (!it2.hasNext()) {
                    hVar = new h(strO);
                    break;
                }
                String location = (String) it2.next();
                try {
                    objI = vVar.f20227a.d(location, str8, str8);
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                if (objI instanceof vf.h) {
                    objI = str8;
                }
                o oVar = (o) objI;
                if (oVar != null) {
                    int i13 = oVar.f20072a;
                    o oVar2 = oVar;
                    if (200 > i13 || i13 >= 300) {
                        oVar2 = str8;
                    }
                    if (oVar2 != 0 && (str2 = oVar2.f20073b) != null) {
                        kotlin.jvm.internal.m.f(location, "location");
                        String strD = f.d(str2, "URLBase");
                        if (strD != null) {
                            if (!sg.r.Y(strD, "http://", true)) {
                                strD = str8;
                            }
                            if (strD != null) {
                                location = strD;
                            }
                        }
                        List<g> listH0 = wf.m.H0(rg.l.K(new rg.b(rg.l.H(sg.i.c(f20226g, str2), new af.p2(location, 14)), new lf.e4(28), 0)), new e(0));
                        boolean zIsEmpty = listH0.isEmpty();
                        kg.c cVar = vVar.f20229c;
                        if (zIsEmpty) {
                            cVar.invoke("[Network] UPnP device without port forwarding skipped: ".concat(f.a(str2)));
                        } else {
                            for (g gVar : listH0) {
                                try {
                                    o oVarH = vVar.h(gVar.f19873a, gVar.f19874b, "GetExternalIPAddress", "");
                                    int i14 = oVarH.f20072a;
                                    objI2 = (200 > i14 || i14 >= 300) ? null : f.d(oVarH.f20073b, "NewExternalIPAddress");
                                } catch (Throwable th3) {
                                    objI2 = n5.i(th3);
                                }
                                if (objI2 instanceof vf.h) {
                                    objI2 = null;
                                }
                                String str9 = (String) objI2;
                                if (str9 == null || sg.k.s0(str9) || str9.equals("0.0.0.0")) {
                                    strO = "The router did not report a public internet address.";
                                } else {
                                    List listH1 = sg.k.H0(str9, new String[]{"."});
                                    ArrayList arrayList3 = new ArrayList();
                                    Iterator it3 = listH1.iterator();
                                    while (it3.hasNext()) {
                                        Integer numA0 = sg.r.a0((String) it3.next());
                                        if (numA0 != null) {
                                            arrayList3.add(numA0);
                                        }
                                    }
                                    if (arrayList3.size() == 4) {
                                        int iIntValue = ((Number) arrayList3.get(0)).intValue();
                                        int iIntValue2 = ((Number) arrayList3.get(1)).intValue();
                                        if (iIntValue != 10 && ((iIntValue != 172 || 16 > iIntValue2 || iIntValue2 >= 32) && ((iIntValue != 192 || iIntValue2 != 168) && ((iIntValue != 100 || 64 > iIntValue2 || iIntValue2 >= 128) && ((iIntValue != 169 || iIntValue2 != 254) && iIntValue != 127 && iIntValue != 0))))) {
                                            StringBuilder sb2 = new StringBuilder("[Network] Router: ");
                                            sb2.append(f.a(str2));
                                            sb2.append(" · ");
                                            String str10 = gVar.f19874b;
                                            sb2.append(sg.k.L0(str10, "service:", str10));
                                            cVar.invoke(sb2.toString());
                                            hVar = new i(new p(new g(gVar.f19873a, gVar.f19874b, f.a(str2)), str9));
                                            break loop2;
                                        }
                                    }
                                    strO = s.f0.o("Router port forwarding is blocked by double NAT or carrier-grade NAT (router internet address ", str9, ").");
                                }
                                str8 = null;
                            }
                        }
                    }
                }
                str8 = null;
            }
        } else {
            hVar = new h("Router port forwarding is not available on this network. Turn on UPnP in the router.");
        }
        if (!(hVar instanceof i)) {
            if (!(hVar instanceof h)) {
                throw new bb.m(false);
            }
            ArrayList arrayList4 = new ArrayList(wf.n.T(list, 10));
            Iterator it4 = list.iterator();
            while (it4.hasNext()) {
                arrayList4.add(new j(((h) hVar).f19894e));
            }
            return arrayList4;
        }
        i iVar = (i) hVar;
        ArrayList arrayList5 = new ArrayList(wf.n.T(list, 10));
        Iterator it5 = list.iterator();
        while (it5.hasNext()) {
            n nVar = (n) it5.next();
            p pVar = iVar.f19914e;
            g gVar2 = pVar.f20099a;
            String str11 = gVar2.f19874b;
            String str12 = gVar2.f19873a;
            int i15 = nVar.f20050a;
            String str13 = nVar.f20051b;
            i iVar2 = iVar;
            d dVarB = vVar.b(str12, str11, i15, i15, str13, str, 0);
            if (dVarB.f19798a) {
                objC = c(pVar, nVar, gVar2, str, i12);
                str6 = str7;
                i11 = i12;
                arrayList2 = arrayList5;
                it = it5;
            } else {
                Integer num = dVarB.f19799b;
                it = it5;
                if (num != null && num.intValue() == 718) {
                    try {
                        o oVarH2 = vVar.h(str12, str11, "GetSpecificPortMappingEntry", sg.l.I("\n            <NewRemoteHost></NewRemoteHost>\n            <NewExternalPort>" + i15 + "</NewExternalPort>\n            <NewProtocol>" + str13 + "</NewProtocol>\n        "));
                        int i16 = oVarH2.f20072a;
                        if (200 > i16 || i16 >= 300) {
                            oVarH2 = null;
                        }
                        if (oVarH2 != null) {
                            try {
                                objI3 = f.d(oVarH2.f20073b, "NewInternalClient");
                            } catch (Throwable th4) {
                                th = th4;
                                objI3 = n5.i(th);
                            }
                        } else {
                            objI3 = null;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                    if (objI3 instanceof vf.h) {
                        objI3 = null;
                    }
                    String str14 = (String) objI3;
                    if (str14 == null || str14.equals(str)) {
                        vVar.d(str12, str11, i15, str13);
                        int i17 = nVar.f20050a;
                        str3 = str7;
                        str4 = " (";
                        i4 = i15;
                        arrayList = arrayList5;
                        str5 = str13;
                        dVarB = vVar.b(str12, str11, i17, i17, nVar.f20051b, str, 0);
                        if (dVarB.f19798a) {
                            objC = c(pVar, nVar, gVar2, str, 0);
                            i11 = 0;
                        } else {
                            i10 = 0;
                        }
                        arrayList2 = arrayList;
                        str6 = str3;
                    } else {
                        StringBuilder sb3 = new StringBuilder("Port ");
                        sb3.append(i15);
                        sb3.append(" (");
                        sb3.append(str13);
                        sb3.append(") is already forwarded to another device (");
                        objC = new j(l.c.n(sb3, str14, ") on this network."));
                        str6 = str7;
                        arrayList2 = arrayList5;
                        i11 = 0;
                    }
                } else {
                    i4 = i15;
                    str3 = str7;
                    arrayList = arrayList5;
                    i10 = 0;
                    str5 = str13;
                    str4 = " (";
                }
                Integer num2 = dVarB.f19799b;
                if (num2 != null && num2.intValue() == 718) {
                    i11 = i10;
                } else {
                    int i18 = nVar.f20050a;
                    i11 = i10;
                    d dVarB2 = b(str12, str11, i18, i18, nVar.f20051b, str, 3600);
                    if (dVarB2.f19798a) {
                        objC = c(pVar, nVar, gVar2, str, 3600);
                        arrayList2 = arrayList;
                        str6 = str3;
                    } else if (dVarB2.f19799b != null) {
                        dVarB = dVarB2;
                    }
                }
                Integer num3 = dVarB.f19799b;
                if (num3 != null && num3.intValue() == 718) {
                    string = "Port " + i4 + str4 + str5 + ") is already forwarded on this router. Remove that rule in the router and start again.";
                } else {
                    if ((num3 != null && num3.intValue() == 606) || (num3 != null && num3.intValue() == 401)) {
                        str6 = str3;
                        string = "The router does not allow apps to forward ports. Turn on UPnP in the router settings.";
                    } else if (num3 == null) {
                        string = "The router refused the port forwarding request.";
                    } else {
                        StringBuilder sb4 = new StringBuilder("The router refused the port forwarding request (UPnP error ");
                        sb4.append(num3.intValue());
                        str6 = str3;
                        sb4.append(str6);
                        string = sb4.toString();
                    }
                    objC = new j(string);
                    arrayList2 = arrayList;
                }
                str6 = str3;
                objC = new j(string);
                arrayList2 = arrayList;
            }
            arrayList2.add(objC);
            it5 = it;
            arrayList5 = arrayList2;
            str7 = str6;
            iVar = iVar2;
            i12 = i11;
            vVar = this;
        }
        return arrayList5;
    }

    public final Object g(m mVar, j4 j4Var) {
        bh.e eVar = ug.p0.f33590a;
        return ug.e0.P(bh.d.f2868b, new t(this, mVar, null, 1), j4Var);
    }

    public final o h(String str, String str2, String str3, String str4) {
        StringBuilder sbL = a4.a.l("\n            <?xml version=\"1.0\"?>\n            <s:Envelope xmlns:s=\"http://schemas.xmlsoap.org/soap/envelope/\" s:encodingStyle=\"http://schemas.xmlsoap.org/soap/encoding/\">\n              <s:Body>\n                <u:", str3, " xmlns:u=\"", str2, "\">\n                  ");
        sbL.append(str4);
        sbL.append("\n                </u:");
        sbL.append(str3);
        sbL.append(">\n              </s:Body>\n            </s:Envelope>\n        ");
        return this.f20227a.d(str, sg.l.I(sbL.toString()), str2 + '#' + str3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(Context context, int i4, String str, cg.c cVar) throws Throwable {
        u uVar;
        if (cVar instanceof u) {
            uVar = (u) cVar;
            int i10 = uVar.f20195c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                uVar.f20195c = i10 - Integer.MIN_VALUE;
            } else {
                uVar = new u(this, cVar);
            }
        } else {
            uVar = new u(this, cVar);
        }
        Object objP = uVar.f20193a;
        bg.a aVar = bg.a.f2840a;
        int i11 = uVar.f20195c;
        if (i11 == 0) {
            n5.y(objP);
            List listE = th.E(new n(i4, str));
            uVar.f20195c = 1;
            bh.e eVar = ug.p0.f33590a;
            objP = ug.e0.P(bh.d.f2868b, new af.s(this, context, listE, null, 6), uVar);
            if (objP == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(objP);
        }
        return wf.m.k0((List) objP);
    }
}
