package gatewayprotocol.v1;

import com.google.protobuf.Internal;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class h0 implements Internal.ListAdapter.Converter {
    @Override // com.google.protobuf.Internal.ListAdapter.Converter
    public final Object convert(Object obj) {
        InitializationRequestOuterClass.QuickCapabilities.Android.Capability capabilityForNumber = InitializationRequestOuterClass.QuickCapabilities.Android.Capability.forNumber(((Integer) obj).intValue());
        return capabilityForNumber == null ? InitializationRequestOuterClass.QuickCapabilities.Android.Capability.UNRECOGNIZED : capabilityForNumber;
    }
}
