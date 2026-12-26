package okhttp3.internal.http;

import java.net.ProtocolException;
import kotlin.jvm.internal.m;
import okhttp3.Protocol;
import sg.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusLine {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Companion f29209d = new Companion(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Protocol f29210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f29211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f29212c;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(int i4) {
            this();
        }

        public static StatusLine a(String statusLine) throws ProtocolException {
            Protocol protocol;
            int i4;
            String strSubstring;
            m.f(statusLine, "statusLine");
            if (r.Y(statusLine, "HTTP/1.", false)) {
                i4 = 9;
                if (statusLine.length() < 9 || statusLine.charAt(8) != ' ') {
                    throw new ProtocolException("Unexpected status line: ".concat(statusLine));
                }
                int iCharAt = statusLine.charAt(7) - '0';
                if (iCharAt == 0) {
                    protocol = Protocol.HTTP_1_0;
                } else {
                    if (iCharAt != 1) {
                        throw new ProtocolException("Unexpected status line: ".concat(statusLine));
                    }
                    protocol = Protocol.HTTP_1_1;
                }
            } else {
                if (!r.Y(statusLine, "ICY ", false)) {
                    throw new ProtocolException("Unexpected status line: ".concat(statusLine));
                }
                protocol = Protocol.HTTP_1_0;
                i4 = 4;
            }
            int i10 = i4 + 3;
            if (statusLine.length() < i10) {
                throw new ProtocolException("Unexpected status line: ".concat(statusLine));
            }
            try {
                String strSubstring2 = statusLine.substring(i4, i10);
                m.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                int i11 = Integer.parseInt(strSubstring2);
                if (statusLine.length() <= i10) {
                    strSubstring = "";
                } else {
                    if (statusLine.charAt(i10) != ' ') {
                        throw new ProtocolException("Unexpected status line: ".concat(statusLine));
                    }
                    strSubstring = statusLine.substring(i4 + 4);
                    m.e(strSubstring, "this as java.lang.String).substring(startIndex)");
                }
                return new StatusLine(protocol, i11, strSubstring);
            } catch (NumberFormatException unused) {
                throw new ProtocolException("Unexpected status line: ".concat(statusLine));
            }
        }

        private Companion() {
        }
    }

    public StatusLine(Protocol protocol, int i4, String message) {
        m.f(protocol, "protocol");
        m.f(message, "message");
        this.f29210a = protocol;
        this.f29211b = i4;
        this.f29212c = message;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (this.f29210a == Protocol.HTTP_1_0) {
            sb2.append("HTTP/1.0");
        } else {
            sb2.append("HTTP/1.1");
        }
        sb2.append(' ');
        sb2.append(this.f29211b);
        sb2.append(' ');
        sb2.append(this.f29212c);
        String string = sb2.toString();
        m.e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
