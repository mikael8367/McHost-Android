package yh;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class k implements i0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f36715c = String.valueOf('?');

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Charset f36716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f36717b;

    public k(Charset charset, boolean z2) {
        this.f36716a = charset;
        this.f36717b = z2;
    }

    @Override // yh.i0
    public final String a(byte[] bArr) {
        CharsetDecoder charsetDecoderReplaceWith;
        boolean z2 = this.f36717b;
        Charset charset = this.f36716a;
        if (z2) {
            CharsetDecoder charsetDecoderNewDecoder = charset.newDecoder();
            CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
            charsetDecoderReplaceWith = charsetDecoderNewDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).replaceWith(f36715c);
        } else {
            CharsetDecoder charsetDecoderNewDecoder2 = charset.newDecoder();
            CodingErrorAction codingErrorAction2 = CodingErrorAction.REPORT;
            charsetDecoderReplaceWith = charsetDecoderNewDecoder2.onMalformedInput(codingErrorAction2).onUnmappableCharacter(codingErrorAction2);
        }
        return charsetDecoderReplaceWith.decode(ByteBuffer.wrap(bArr)).toString();
    }
}
