package okhttp3.internal.http2;

import com.google.protobuf.CodedOutputStream;
import com.unity3d.services.core.network.model.HttpRequest;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.m;
import okhttp3.internal.Util;
import ph.b;
import ph.b0;
import ph.h;
import ph.k;
import wf.l;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class Hpack {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Hpack f29253a = new Hpack();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Header[] f29254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Map f29255c;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Reader {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final b0 f29258c;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f29261f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f29262g;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f29256a = CodedOutputStream.DEFAULT_BUFFER_SIZE;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList f29257b = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Header[] f29259d = new Header[8];

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f29260e = 7;

        public Reader(Http2Reader.ContinuationSource continuationSource) {
            this.f29258c = b.c(continuationSource);
        }

        public final int a(int i4) {
            int i10;
            int i11 = 0;
            if (i4 > 0) {
                int length = this.f29259d.length;
                while (true) {
                    length--;
                    i10 = this.f29260e;
                    if (length < i10 || i4 <= 0) {
                        break;
                    }
                    Header header = this.f29259d[length];
                    m.c(header);
                    int i12 = header.f29252c;
                    i4 -= i12;
                    this.f29262g -= i12;
                    this.f29261f--;
                    i11++;
                }
                Header[] headerArr = this.f29259d;
                System.arraycopy(headerArr, i10 + 1, headerArr, i10 + 1 + i11, this.f29261f);
                this.f29260e += i11;
            }
            return i11;
        }

        public final k b(int i4) throws IOException {
            if (i4 >= 0) {
                Hpack hpack = Hpack.f29253a;
                hpack.getClass();
                Header[] headerArr = Hpack.f29254b;
                if (i4 <= headerArr.length - 1) {
                    hpack.getClass();
                    return headerArr[i4].f29250a;
                }
            }
            Hpack.f29253a.getClass();
            int length = this.f29260e + 1 + (i4 - Hpack.f29254b.length);
            if (length >= 0) {
                Header[] headerArr2 = this.f29259d;
                if (length < headerArr2.length) {
                    Header header = headerArr2[length];
                    m.c(header);
                    return header.f29250a;
                }
            }
            throw new IOException("Header index too large " + (i4 + 1));
        }

        public final void c(Header header) {
            this.f29257b.add(header);
            int i4 = header.f29252c;
            int i10 = this.f29256a;
            if (i4 > i10) {
                Header[] headerArr = this.f29259d;
                l.E(0, headerArr.length, null, headerArr);
                this.f29260e = this.f29259d.length - 1;
                this.f29261f = 0;
                this.f29262g = 0;
                return;
            }
            a((this.f29262g + i4) - i10);
            int i11 = this.f29261f + 1;
            Header[] headerArr2 = this.f29259d;
            if (i11 > headerArr2.length) {
                Header[] headerArr3 = new Header[headerArr2.length * 2];
                System.arraycopy(headerArr2, 0, headerArr3, headerArr2.length, headerArr2.length);
                this.f29260e = this.f29259d.length - 1;
                this.f29259d = headerArr3;
            }
            int i12 = this.f29260e;
            this.f29260e = i12 - 1;
            this.f29259d[i12] = header;
            this.f29261f++;
            this.f29262g += i4;
        }

        public final k d() {
            b0 source = this.f29258c;
            byte b10 = source.readByte();
            byte[] bArr = Util.f29067a;
            int i4 = b10 & 255;
            int i10 = 0;
            boolean z2 = (b10 & 128) == 128;
            long jE = e(i4, 127);
            if (!z2) {
                return source.l(jE);
            }
            h hVar = new h();
            Huffman.f29370a.getClass();
            m.f(source, "source");
            Huffman.Node node = Huffman.f29373d;
            Huffman.Node node2 = node;
            int i11 = 0;
            for (long j = 0; j < jE; j++) {
                byte b11 = source.readByte();
                byte[] bArr2 = Util.f29067a;
                i10 = (i10 << 8) | (b11 & 255);
                i11 += 8;
                while (i11 >= 8) {
                    Huffman.Node[] nodeArr = node2.f29374a;
                    m.c(nodeArr);
                    node2 = nodeArr[(i10 >>> (i11 - 8)) & 255];
                    m.c(node2);
                    if (node2.f29374a == null) {
                        hVar.A0(node2.f29375b);
                        i11 -= node2.f29376c;
                        node2 = node;
                    } else {
                        i11 -= 8;
                    }
                }
            }
            while (i11 > 0) {
                Huffman.Node[] nodeArr2 = node2.f29374a;
                m.c(nodeArr2);
                Huffman.Node node3 = nodeArr2[(i10 << (8 - i11)) & 255];
                m.c(node3);
                int i12 = node3.f29376c;
                if (node3.f29374a != null || i12 > i11) {
                    break;
                }
                hVar.A0(node3.f29375b);
                i11 -= i12;
                node2 = node;
            }
            return hVar.l(hVar.f30003b);
        }

        public final int e(int i4, int i10) {
            int i11 = i4 & i10;
            if (i11 < i10) {
                return i11;
            }
            int i12 = 0;
            while (true) {
                byte b10 = this.f29258c.readByte();
                byte[] bArr = Util.f29067a;
                int i13 = b10 & 255;
                if ((b10 & 128) == 0) {
                    return i10 + (i13 << i12);
                }
                i10 += (b10 & 127) << i12;
                i12 += 7;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Writer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final h f29263a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f29265c;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f29269g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f29270h;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f29264b = Integer.MAX_VALUE;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f29266d = CodedOutputStream.DEFAULT_BUFFER_SIZE;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Header[] f29267e = new Header[8];

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f29268f = 7;

        public Writer(h hVar) {
            this.f29263a = hVar;
        }

        public final void a(int i4) {
            int i10;
            if (i4 > 0) {
                int length = this.f29267e.length - 1;
                int i11 = 0;
                while (true) {
                    i10 = this.f29268f;
                    if (length < i10 || i4 <= 0) {
                        break;
                    }
                    Header header = this.f29267e[length];
                    m.c(header);
                    i4 -= header.f29252c;
                    int i12 = this.f29270h;
                    Header header2 = this.f29267e[length];
                    m.c(header2);
                    this.f29270h = i12 - header2.f29252c;
                    this.f29269g--;
                    i11++;
                    length--;
                }
                Header[] headerArr = this.f29267e;
                int i13 = i10 + 1;
                System.arraycopy(headerArr, i13, headerArr, i13 + i11, this.f29269g);
                Header[] headerArr2 = this.f29267e;
                int i14 = this.f29268f + 1;
                Arrays.fill(headerArr2, i14, i14 + i11, (Object) null);
                this.f29268f += i11;
            }
        }

        public final void b(Header header) {
            int i4 = header.f29252c;
            int i10 = this.f29266d;
            if (i4 > i10) {
                Header[] headerArr = this.f29267e;
                l.E(0, headerArr.length, null, headerArr);
                this.f29268f = this.f29267e.length - 1;
                this.f29269g = 0;
                this.f29270h = 0;
                return;
            }
            a((this.f29270h + i4) - i10);
            int i11 = this.f29269g + 1;
            Header[] headerArr2 = this.f29267e;
            if (i11 > headerArr2.length) {
                Header[] headerArr3 = new Header[headerArr2.length * 2];
                System.arraycopy(headerArr2, 0, headerArr3, headerArr2.length, headerArr2.length);
                this.f29268f = this.f29267e.length - 1;
                this.f29267e = headerArr3;
            }
            int i12 = this.f29268f;
            this.f29268f = i12 - 1;
            this.f29267e[i12] = header;
            this.f29269g++;
            this.f29270h += i4;
        }

        public final void c(k data) throws EOFException {
            m.f(data, "data");
            Huffman.f29370a.getClass();
            int iD = data.d();
            long j = 0;
            long j10 = 0;
            for (int i4 = 0; i4 < iD; i4++) {
                byte bI = data.i(i4);
                byte[] bArr = Util.f29067a;
                j10 += (long) Huffman.f29372c[bI & 255];
            }
            int i10 = (int) ((j10 + ((long) 7)) >> 3);
            int iD2 = data.d();
            h hVar = this.f29263a;
            if (i10 >= iD2) {
                e(data.d(), 127, 0);
                hVar.y0(data);
                return;
            }
            h hVar2 = new h();
            Huffman.f29370a.getClass();
            int iD3 = data.d();
            int i11 = 0;
            for (int i12 = 0; i12 < iD3; i12++) {
                byte bI2 = data.i(i12);
                byte[] bArr2 = Util.f29067a;
                int i13 = bI2 & 255;
                int i14 = Huffman.f29371b[i13];
                byte b10 = Huffman.f29372c[i13];
                j = (j << b10) | ((long) i14);
                i11 += b10;
                while (i11 >= 8) {
                    i11 -= 8;
                    hVar2.A0((int) (j >> i11));
                }
            }
            if (i11 > 0) {
                hVar2.A0((int) ((j << (8 - i11)) | (255 >>> i11)));
            }
            k kVarL = hVar2.l(hVar2.f30003b);
            e(kVarL.d(), 127, 128);
            hVar.y0(kVarL);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x006e  */
        public final void d(ArrayList arrayList) throws EOFException {
            int length;
            int length2;
            if (this.f29265c) {
                int i4 = this.f29264b;
                if (i4 < this.f29266d) {
                    e(i4, 31, 32);
                }
                this.f29265c = false;
                this.f29264b = Integer.MAX_VALUE;
                e(this.f29266d, 31, 32);
            }
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                Header header = (Header) arrayList.get(i10);
                k kVarP = header.f29250a.p();
                k kVar = header.f29251b;
                Hpack.f29253a.getClass();
                Integer num = (Integer) Hpack.f29255c.get(kVarP);
                if (num != null) {
                    int iIntValue = num.intValue();
                    length2 = iIntValue + 1;
                    if (2 > length2 || length2 >= 8) {
                        length = length2;
                        length2 = -1;
                    } else {
                        Header[] headerArr = Hpack.f29254b;
                        if (m.a(headerArr[iIntValue].f29251b, kVar)) {
                            length = length2;
                        } else if (m.a(headerArr[length2].f29251b, kVar)) {
                            length2 = iIntValue + 2;
                            length = length2;
                        } else {
                            length = length2;
                            length2 = -1;
                        }
                    }
                } else {
                    length = -1;
                    length2 = -1;
                }
                if (length2 == -1) {
                    int length3 = this.f29267e.length;
                    for (int i11 = this.f29268f + 1; i11 < length3; i11++) {
                        Header header2 = this.f29267e[i11];
                        m.c(header2);
                        if (m.a(header2.f29250a, kVarP)) {
                            Header header3 = this.f29267e[i11];
                            m.c(header3);
                            if (m.a(header3.f29251b, kVar)) {
                                int i12 = i11 - this.f29268f;
                                Hpack.f29253a.getClass();
                                length2 = Hpack.f29254b.length + i12;
                                break;
                            } else if (length == -1) {
                                int i13 = i11 - this.f29268f;
                                Hpack.f29253a.getClass();
                                length = i13 + Hpack.f29254b.length;
                            }
                        }
                    }
                }
                if (length2 != -1) {
                    e(length2, 127, 128);
                } else if (length == -1) {
                    this.f29263a.A0(64);
                    c(kVarP);
                    c(kVar);
                    b(header);
                } else {
                    k prefix = Header.f29244d;
                    kVarP.getClass();
                    m.f(prefix, "prefix");
                    if (!kVarP.l(0, prefix, prefix.d()) || m.a(Header.f29249i, kVarP)) {
                        e(length, 63, 64);
                        c(kVar);
                        b(header);
                    } else {
                        e(length, 15, 0);
                        c(kVar);
                    }
                }
            }
        }

        public final void e(int i4, int i10, int i11) {
            h hVar = this.f29263a;
            if (i4 < i10) {
                hVar.A0(i4 | i11);
                return;
            }
            hVar.A0(i11 | i10);
            int i12 = i4 - i10;
            while (i12 >= 128) {
                hVar.A0(128 | (i12 & 127));
                i12 >>>= 7;
            }
            hVar.A0(i12);
        }
    }

    static {
        Header header = new Header(Header.f29249i, "");
        k kVar = Header.f29246f;
        Header header2 = new Header(kVar, "GET");
        Header header3 = new Header(kVar, "POST");
        k kVar2 = Header.f29247g;
        Header header4 = new Header(kVar2, "/");
        Header header5 = new Header(kVar2, "/index.html");
        k kVar3 = Header.f29248h;
        Header header6 = new Header(kVar3, "http");
        Header header7 = new Header(kVar3, HttpRequest.DEFAULT_SCHEME);
        k kVar4 = Header.f29245e;
        Header[] headerArr = {header, header2, header3, header4, header5, header6, header7, new Header(kVar4, "200"), new Header(kVar4, "204"), new Header(kVar4, "206"), new Header(kVar4, "304"), new Header(kVar4, "400"), new Header(kVar4, "404"), new Header(kVar4, "500"), new Header("accept-charset", ""), new Header("accept-encoding", "gzip, deflate"), new Header("accept-language", ""), new Header("accept-ranges", ""), new Header("accept", ""), new Header("access-control-allow-origin", ""), new Header("age", ""), new Header("allow", ""), new Header("authorization", ""), new Header("cache-control", ""), new Header("content-disposition", ""), new Header("content-encoding", ""), new Header("content-language", ""), new Header("content-length", ""), new Header("content-location", ""), new Header("content-range", ""), new Header("content-type", ""), new Header("cookie", ""), new Header("date", ""), new Header("etag", ""), new Header("expect", ""), new Header("expires", ""), new Header("from", ""), new Header("host", ""), new Header("if-match", ""), new Header("if-modified-since", ""), new Header("if-none-match", ""), new Header("if-range", ""), new Header("if-unmodified-since", ""), new Header("last-modified", ""), new Header("link", ""), new Header("location", ""), new Header("max-forwards", ""), new Header("proxy-authenticate", ""), new Header("proxy-authorization", ""), new Header("range", ""), new Header("referer", ""), new Header("refresh", ""), new Header("retry-after", ""), new Header("server", ""), new Header("set-cookie", ""), new Header("strict-transport-security", ""), new Header("transfer-encoding", ""), new Header("user-agent", ""), new Header("vary", ""), new Header("via", ""), new Header("www-authenticate", "")};
        f29254b = headerArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(headerArr.length);
        int length = headerArr.length;
        for (int i4 = 0; i4 < length; i4++) {
            if (!linkedHashMap.containsKey(headerArr[i4].f29250a)) {
                linkedHashMap.put(headerArr[i4].f29250a, Integer.valueOf(i4));
            }
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        m.e(mapUnmodifiableMap, "unmodifiableMap(result)");
        f29255c = mapUnmodifiableMap;
    }

    private Hpack() {
    }

    public static void a(k name) {
        m.f(name, "name");
        int iD = name.d();
        for (int i4 = 0; i4 < iD; i4++) {
            byte bI = name.i(i4);
            if (65 <= bI && bI < 91) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: ".concat(name.q()));
            }
        }
    }
}
