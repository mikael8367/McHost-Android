package cf;

import android.content.Context;
import com.fatfrog.mchost.R;
import com.unity3d.services.core.network.model.HttpRequest;
import java.io.IOException;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import okhttp3.Call;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class of implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4520a;

    public /* synthetic */ of(int i4) {
        this.f4520a = i4;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:51:0x010d  */
    /* JADX WARN: Code duplicated, block: B:65:0x0158  */
    /* JADX WARN: Code duplicated, block: B:70:0x016c  */
    /* JADX WARN: Code duplicated, block: B:72:0x016f  */
    /* JADX WARN: Code duplicated, block: B:77:0x0184  */
    @Override // kg.c
    public final Object invoke(Object obj) throws IOException {
        String str;
        URI uri;
        String str2;
        Object objI;
        String path;
        switch (this.f4520a) {
            case 0:
                kotlin.jvm.internal.m.f((Call) obj, "it");
                return vf.r.f34459a;
            case 1:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 2:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 3:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 4:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 5:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 6:
                Byte b10 = (Byte) obj;
                b10.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b10}, 1));
            case 7:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 8:
                String token = (String) obj;
                kotlin.jvm.internal.m.f(token, "token");
                if (sg.k.f0(token, '\"') || sg.k.f0(token, '\\')) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                return a4.a.f('\"', "\"", token);
            case 9:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 10:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 11:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 12:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 13:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 14:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 15:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 16:
                Files.delete((Path) obj);
                return vf.r.f34459a;
            case 17:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 18:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 19:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 20:
                Byte b11 = (Byte) obj;
                b11.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b11}, 1));
            case 21:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 22:
                String line = (String) obj;
                kotlin.jvm.internal.m.f(line, "line");
                String string = sg.k.Z0(line).toString();
                return Boolean.valueOf(sg.r.Y(string, "#", false) || sg.r.Y(string, "REM ", true) || sg.r.Y(string, "::", false));
            case 23:
                sg.g match = (sg.g) obj;
                kotlin.jvm.internal.m.f(match, "match");
                String str3 = (String) wf.m.n0(1, match.a());
                if (str3 == null) {
                    str3 = (String) wf.m.n0(2, match.a());
                    if (str3 != null || sg.k.s0(str3)) {
                        str3 = null;
                    }
                    if (str3 == null) {
                        str = (String) wf.m.n0(3, match.a());
                        if (str != null || sg.k.s0(str)) {
                            str3 = null;
                        } else {
                            str3 = str;
                        }
                    }
                } else {
                    if (sg.k.s0(str3)) {
                        str3 = null;
                    }
                    if (str3 == null) {
                        str3 = (String) wf.m.n0(2, match.a());
                        if (str3 != null) {
                            str3 = null;
                        } else {
                            str3 = null;
                        }
                        if (str3 == null) {
                            str = (String) wf.m.n0(3, match.a());
                            if (str != null) {
                                str3 = null;
                            } else {
                                str3 = null;
                            }
                        }
                    }
                }
                if (str3 == null) {
                    return null;
                }
                List list = ui.f5034a;
                return ui.j(str3);
            case 24:
                sg.g it = (sg.g) obj;
                kotlin.jvm.internal.m.f(it, "it");
                return (String) ((sg.f) it.a()).get(1);
            case 25:
                sg.g it2 = (sg.g) obj;
                kotlin.jvm.internal.m.f(it2, "it");
                return (String) ((sg.f) it2.a()).get(1);
            case 26:
                String it3 = (String) obj;
                kotlin.jvm.internal.m.f(it3, "it");
                try {
                    uri = new URI(it3);
                    break;
                } catch (Exception unused) {
                    uri = null;
                }
                if (uri != null && kotlin.jvm.internal.m.a(uri.getScheme(), HttpRequest.DEFAULT_SCHEME) && wf.l.W(new String[]{"edge.forgecdn.net", "mediafilez.forgecdn.net"}).contains(uri.getHost()) && uri.getRawUserInfo() == null && uri.getFragment() == null && wf.l.W(new Integer[]{-1, 443}).contains(Integer.valueOf(uri.getPort()))) {
                    String path2 = uri.getPath();
                    kotlin.jvm.internal.m.e(path2, "getPath(...)");
                    List listG0 = sg.k.G0(path2, new char[]{'/'}, 6);
                    if (listG0.isEmpty()) {
                        path = uri.getPath();
                        kotlin.jvm.internal.m.e(path, "getPath(...)");
                        if (!sg.k.f0(path, '\\')) {
                            String string2 = uri.toString();
                            kotlin.jvm.internal.m.e(string2, "toString(...)");
                            return string2;
                        }
                    } else {
                        Iterator it4 = listG0.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                path = uri.getPath();
                                kotlin.jvm.internal.m.e(path, "getPath(...)");
                                if (!sg.k.f0(path, '\\')) {
                                    String string3 = uri.toString();
                                    kotlin.jvm.internal.m.e(string3, "toString(...)");
                                    return string3;
                                }
                            } else if (!kotlin.jvm.internal.m.a((String) it4.next(), "..")) {
                            }
                        }
                    }
                }
                Context context = qf.c.f30553c;
                if (context != null) {
                    try {
                        objI = context.getString(R.string.cf_e_bad_file);
                    } catch (Throwable th2) {
                        objI = n5.i(th2);
                    }
                    str2 = (String) (objI instanceof vf.h ? null : objI);
                    if (str2 == null) {
                        str2 = "This CurseForge file cannot be installed automatically.";
                    }
                    break;
                } else {
                    str2 = "This CurseForge file cannot be installed automatically.";
                }
                throw new sc("INVALID_URL", str2, wf.u.f35061a);
            case 27:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 28:
                kotlin.jvm.internal.m.f((String) obj, "it");
                return vf.r.f34459a;
            default:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
        }
    }
}
