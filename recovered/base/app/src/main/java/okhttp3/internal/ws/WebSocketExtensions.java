package okhttp3.internal.ws;

import kotlin.jvm.internal.m;
import l.c;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class WebSocketExtensions {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Companion f29496g = new Companion(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f29497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f29498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f29499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f29500d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f29501e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f29502f;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(int i4) {
            this();
        }

        private Companion() {
        }
    }

    public WebSocketExtensions() {
        this(false, null, false, null, false, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WebSocketExtensions)) {
            return false;
        }
        WebSocketExtensions webSocketExtensions = (WebSocketExtensions) obj;
        return this.f29497a == webSocketExtensions.f29497a && m.a(this.f29498b, webSocketExtensions.f29498b) && this.f29499c == webSocketExtensions.f29499c && m.a(this.f29500d, webSocketExtensions.f29500d) && this.f29501e == webSocketExtensions.f29501e && this.f29502f == webSocketExtensions.f29502f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v11, types: [int] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v9, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r3v4, types: [int] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v8 */
    public final int hashCode() {
        boolean z2 = this.f29497a;
        ?? r7 = z2;
        if (z2) {
            r7 = 1;
        }
        int i4 = r7 * 31;
        Integer num = this.f29498b;
        int iHashCode = (i4 + (num == null ? 0 : num.hashCode())) * 31;
        boolean z8 = this.f29499c;
        ?? r10 = z8;
        if (z8) {
            r10 = 1;
        }
        int i10 = (iHashCode + r10) * 31;
        Integer num2 = this.f29500d;
        int iHashCode2 = (i10 + (num2 != null ? num2.hashCode() : 0)) * 31;
        boolean z10 = this.f29501e;
        ?? r11 = z10;
        if (z10) {
            r11 = 1;
        }
        int i11 = (iHashCode2 + r11) * 31;
        boolean z11 = this.f29502f;
        return i11 + (z11 ? 1 : z11);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("WebSocketExtensions(perMessageDeflate=");
        sb2.append(this.f29497a);
        sb2.append(", clientMaxWindowBits=");
        sb2.append(this.f29498b);
        sb2.append(", clientNoContextTakeover=");
        sb2.append(this.f29499c);
        sb2.append(", serverMaxWindowBits=");
        sb2.append(this.f29500d);
        sb2.append(", serverNoContextTakeover=");
        sb2.append(this.f29501e);
        sb2.append(", unknownValues=");
        return c.o(sb2, this.f29502f, ')');
    }

    public WebSocketExtensions(boolean z2, Integer num, boolean z8, Integer num2, boolean z10, boolean z11) {
        this.f29497a = z2;
        this.f29498b = num;
        this.f29499c = z8;
        this.f29500d = num2;
        this.f29501e = z10;
        this.f29502f = z11;
    }
}
