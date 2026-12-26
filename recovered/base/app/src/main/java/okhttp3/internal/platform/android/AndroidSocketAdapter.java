package okhttp3.internal.platform.android;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.m;
import okhttp3.internal.platform.AndroidPlatform;
import okhttp3.internal.platform.Platform;
import sg.a;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public class AndroidSocketAdapter implements SocketAdapter {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Companion f29423f = new Companion(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AndroidSocketAdapter$Companion$factory$1 f29424g = new AndroidSocketAdapter$Companion$factory$1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f29425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Method f29426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Method f29427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Method f29428d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Method f29429e;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(int i4) {
            this();
        }

        private Companion() {
        }
    }

    public AndroidSocketAdapter(Class cls) throws NoSuchMethodException {
        this.f29425a = cls;
        Method declaredMethod = cls.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE);
        m.e(declaredMethod, "sslSocketClass.getDeclar…:class.javaPrimitiveType)");
        this.f29426b = declaredMethod;
        this.f29427c = cls.getMethod("setHostname", String.class);
        this.f29428d = cls.getMethod("getAlpnSelectedProtocol", null);
        this.f29429e = cls.getMethod("setAlpnProtocols", byte[].class);
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    public final boolean a(SSLSocket sSLSocket) {
        return this.f29425a.isInstance(sSLSocket);
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    public final String b(SSLSocket sSLSocket) {
        if (this.f29425a.isInstance(sSLSocket)) {
            try {
                byte[] bArr = (byte[]) this.f29428d.invoke(sSLSocket, null);
                if (bArr != null) {
                    return new String(bArr, a.f32172a);
                }
            } catch (IllegalAccessException e10) {
                throw new AssertionError(e10);
            } catch (InvocationTargetException e11) {
                Throwable cause = e11.getCause();
                if (!(cause instanceof NullPointerException) || !m.a(((NullPointerException) cause).getMessage(), "ssl == null")) {
                    throw new AssertionError(e11);
                }
            }
        }
        return null;
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    public final void c(SSLSocket sSLSocket, String str, List protocols) {
        m.f(protocols, "protocols");
        if (this.f29425a.isInstance(sSLSocket)) {
            try {
                this.f29426b.invoke(sSLSocket, Boolean.TRUE);
                if (str != null) {
                    this.f29427c.invoke(sSLSocket, str);
                }
                Method method = this.f29429e;
                Platform.f29412a.getClass();
                method.invoke(sSLSocket, Platform.Companion.b(protocols));
            } catch (IllegalAccessException e10) {
                throw new AssertionError(e10);
            } catch (InvocationTargetException e11) {
                throw new AssertionError(e11);
            }
        }
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    public final boolean isSupported() {
        AndroidPlatform.f29385f.getClass();
        return AndroidPlatform.f29386g;
    }
}
