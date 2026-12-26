package com.unity3d.ads.core.domain;

import android.content.Context;
import cf.n5;
import com.google.protobuf.ByteString;
import com.google.protobuf.kotlin.ByteStringsKt;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.UnityAdsErrorKt;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.LoadAdType;
import com.unity3d.ads.core.data.model.LoadConfigurationInternal;
import com.unity3d.ads.core.data.model.LoadResult;
import com.unity3d.ads.core.data.model.OperationType;
import com.unity3d.ads.core.data.model.exception.GatewayException;
import com.unity3d.ads.core.data.model.exception.NetworkTimeoutException;
import com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException;
import com.unity3d.ads.core.data.repository.AdRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.extensions.ErrorExtensionsKt;
import com.unity3d.ads.gatewayclient.GatewayClient;
import com.unity3d.ads.gatewayclient.RequestPolicy;
import com.unity3d.services.UnityAdsConstants;
import gatewayprotocol.v1.AdFormatOuterClass;
import gatewayprotocol.v1.AdPlayerConfigResponseOuterClass;
import gatewayprotocol.v1.AdRequestOuterClass;
import gatewayprotocol.v1.AdResponseKt;
import gatewayprotocol.v1.AdResponseOuterClass;
import gatewayprotocol.v1.CampaignMetadataOuterClass;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.v1.ErrorOuterClass;
import gatewayprotocol.v1.HeaderBiddingAdMarkupOuterClass;
import gatewayprotocol.v1.UniversalRequestOuterClass;
import gatewayprotocol.v1.UniversalResponseOuterClass;
import gatewayprotocol.v1.WebviewConfiguration;
import java.util.Map;
import kotlin.jvm.internal.m;
import ug.c0;
import ug.e0;
import ug.y;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidLoad implements Load {
    private final AdRepository adRepository;
    private final y defaultDispatcher;
    private final GatewayClient gatewayClient;
    private final GetAdPlayerConfigRequest getAdPlayerConfigRequest;
    private final GetAdRequest getAdRequest;
    private final GetRequestPolicy getRequestPolicy;
    private final HandleGatewayAdResponse handleGatewayAdResponse;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SessionRepository sessionRepository;
    private final ValidateExtrasSize validateExtrasSize;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidLoad$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.AndroidLoad$invoke$2", f = "AndroidLoad.kt", l = {101, 105, 123, 127, 170}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends cg.i implements kg.e {
        final /* synthetic */ AdRequestOuterClass.BannerSize $bannerSize;
        final /* synthetic */ Context $context;
        final /* synthetic */ HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup $headerBiddingAdMarkup;
        final /* synthetic */ UnityAdsLoadOptions $loadOptions;
        final /* synthetic */ ByteString $opportunityId;
        final /* synthetic */ String $placement;
        int I$0;
        int I$1;
        int I$2;
        long J$0;
        long J$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;
        final /* synthetic */ AndroidLoad this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(AdRequestOuterClass.BannerSize bannerSize, UnityAdsLoadOptions unityAdsLoadOptions, AndroidLoad androidLoad, HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup, ByteString byteString, String str, Context context, ag.c cVar) {
            super(2, cVar);
            this.$bannerSize = bannerSize;
            this.$loadOptions = unityAdsLoadOptions;
            this.this$0 = androidLoad;
            this.$headerBiddingAdMarkup = headerBiddingAdMarkup;
            this.$opportunityId = byteString;
            this.$placement = str;
            this.$context = context;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$bannerSize, this.$loadOptions, this.this$0, this.$headerBiddingAdMarkup, this.$opportunityId, this.$placement, this.$context, cVar);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        /* JADX WARN: Code duplicated, block: B:110:0x0377  */
        /* JADX WARN: Code duplicated, block: B:111:0x037a  */
        /* JADX WARN: Code duplicated, block: B:114:0x038d A[Catch: UnityAdsNetworkException -> 0x0394, TryCatch #25 {UnityAdsNetworkException -> 0x0394, blocks: (B:108:0x036b, B:112:0x037c, B:114:0x038d, B:118:0x039b), top: B:313:0x036b }] */
        /* JADX WARN: Code duplicated, block: B:117:0x0399  */
        /* JADX WARN: Code duplicated, block: B:158:0x04a6  */
        /* JADX WARN: Code duplicated, block: B:177:0x050d  */
        /* JADX WARN: Code duplicated, block: B:178:0x0510  */
        /* JADX WARN: Code duplicated, block: B:181:0x0523 A[Catch: UnityAdsNetworkException -> 0x052a, TryCatch #8 {UnityAdsNetworkException -> 0x052a, blocks: (B:175:0x0501, B:179:0x0512, B:181:0x0523, B:185:0x0532, B:188:0x0550, B:190:0x0569, B:195:0x0576, B:196:0x059d, B:198:0x0610, B:199:0x061a, B:201:0x0627, B:202:0x0638), top: B:281:0x0501 }] */
        /* JADX WARN: Code duplicated, block: B:184:0x0530  */
        /* JADX WARN: Code duplicated, block: B:188:0x0550 A[Catch: UnityAdsNetworkException -> 0x052a, TRY_ENTER, TryCatch #8 {UnityAdsNetworkException -> 0x052a, blocks: (B:175:0x0501, B:179:0x0512, B:181:0x0523, B:185:0x0532, B:188:0x0550, B:190:0x0569, B:195:0x0576, B:196:0x059d, B:198:0x0610, B:199:0x061a, B:201:0x0627, B:202:0x0638), top: B:281:0x0501 }] */
        /* JADX WARN: Code duplicated, block: B:190:0x0569 A[Catch: UnityAdsNetworkException -> 0x052a, TryCatch #8 {UnityAdsNetworkException -> 0x052a, blocks: (B:175:0x0501, B:179:0x0512, B:181:0x0523, B:185:0x0532, B:188:0x0550, B:190:0x0569, B:195:0x0576, B:196:0x059d, B:198:0x0610, B:199:0x061a, B:201:0x0627, B:202:0x0638), top: B:281:0x0501 }] */
        /* JADX WARN: Code duplicated, block: B:194:0x0573  */
        /* JADX WARN: Code duplicated, block: B:196:0x059d A[Catch: UnityAdsNetworkException -> 0x052a, TryCatch #8 {UnityAdsNetworkException -> 0x052a, blocks: (B:175:0x0501, B:179:0x0512, B:181:0x0523, B:185:0x0532, B:188:0x0550, B:190:0x0569, B:195:0x0576, B:196:0x059d, B:198:0x0610, B:199:0x061a, B:201:0x0627, B:202:0x0638), top: B:281:0x0501 }] */
        /* JADX WARN: Code duplicated, block: B:198:0x0610 A[Catch: UnityAdsNetworkException -> 0x052a, TryCatch #8 {UnityAdsNetworkException -> 0x052a, blocks: (B:175:0x0501, B:179:0x0512, B:181:0x0523, B:185:0x0532, B:188:0x0550, B:190:0x0569, B:195:0x0576, B:196:0x059d, B:198:0x0610, B:199:0x061a, B:201:0x0627, B:202:0x0638), top: B:281:0x0501 }] */
        /* JADX WARN: Code duplicated, block: B:201:0x0627 A[Catch: UnityAdsNetworkException -> 0x052a, TryCatch #8 {UnityAdsNetworkException -> 0x052a, blocks: (B:175:0x0501, B:179:0x0512, B:181:0x0523, B:185:0x0532, B:188:0x0550, B:190:0x0569, B:195:0x0576, B:196:0x059d, B:198:0x0610, B:199:0x061a, B:201:0x0627, B:202:0x0638), top: B:281:0x0501 }] */
        /* JADX WARN: Code duplicated, block: B:206:0x064e  */
        /* JADX WARN: Code duplicated, block: B:207:0x0651  */
        /* JADX WARN: Code duplicated, block: B:214:0x067a  */
        /* JADX WARN: Code duplicated, block: B:217:0x0683 A[Catch: UnityAdsNetworkException -> 0x06a3, TryCatch #12 {UnityAdsNetworkException -> 0x06a3, blocks: (B:215:0x067d, B:217:0x0683, B:219:0x068d, B:222:0x06a7, B:223:0x06ae, B:227:0x06b9, B:228:0x06bf), top: B:288:0x067d }] */
        /* JADX WARN: Code duplicated, block: B:219:0x068d A[Catch: UnityAdsNetworkException -> 0x06a3, TryCatch #12 {UnityAdsNetworkException -> 0x06a3, blocks: (B:215:0x067d, B:217:0x0683, B:219:0x068d, B:222:0x06a7, B:223:0x06ae, B:227:0x06b9, B:228:0x06bf), top: B:288:0x067d }] */
        /* JADX WARN: Code duplicated, block: B:222:0x06a7 A[Catch: UnityAdsNetworkException -> 0x06a3, TryCatch #12 {UnityAdsNetworkException -> 0x06a3, blocks: (B:215:0x067d, B:217:0x0683, B:219:0x068d, B:222:0x06a7, B:223:0x06ae, B:227:0x06b9, B:228:0x06bf), top: B:288:0x067d }] */
        /* JADX WARN: Code duplicated, block: B:223:0x06ae A[Catch: UnityAdsNetworkException -> 0x06a3, TryCatch #12 {UnityAdsNetworkException -> 0x06a3, blocks: (B:215:0x067d, B:217:0x0683, B:219:0x068d, B:222:0x06a7, B:223:0x06ae, B:227:0x06b9, B:228:0x06bf), top: B:288:0x067d }] */
        /* JADX WARN: Code duplicated, block: B:227:0x06b9 A[Catch: UnityAdsNetworkException -> 0x06a3, TryCatch #12 {UnityAdsNetworkException -> 0x06a3, blocks: (B:215:0x067d, B:217:0x0683, B:219:0x068d, B:222:0x06a7, B:223:0x06ae, B:227:0x06b9, B:228:0x06bf), top: B:288:0x067d }] */
        /* JADX WARN: Code duplicated, block: B:255:0x06f9 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:258:0x070d  */
        /* JADX WARN: Code duplicated, block: B:259:0x0717  */
        /* JADX WARN: Code duplicated, block: B:261:0x071b  */
        /* JADX WARN: Code duplicated, block: B:263:0x072f  */
        /* JADX WARN: Code duplicated, block: B:264:0x0739  */
        /* JADX WARN: Code duplicated, block: B:330:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:331:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:333:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:92:0x0301  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v15 */
        /* JADX WARN: Type inference failed for: r10v18 */
        /* JADX WARN: Type inference failed for: r10v19 */
        /* JADX WARN: Type inference failed for: r10v20, types: [long] */
        /* JADX WARN: Type inference failed for: r10v21, types: [com.unity3d.ads.core.domain.AndroidLoad] */
        /* JADX WARN: Type inference failed for: r10v22 */
        /* JADX WARN: Type inference failed for: r10v37 */
        /* JADX WARN: Type inference failed for: r10v38 */
        /* JADX WARN: Type inference failed for: r10v4 */
        /* JADX WARN: Type inference failed for: r13v14 */
        /* JADX WARN: Type inference failed for: r13v17 */
        /* JADX WARN: Type inference failed for: r13v25 */
        /* JADX WARN: Type inference failed for: r13v26 */
        /* JADX WARN: Type inference failed for: r13v27 */
        /* JADX WARN: Type inference failed for: r13v36, types: [long] */
        /* JADX WARN: Type inference failed for: r13v37 */
        /* JADX WARN: Type inference failed for: r13v39 */
        /* JADX WARN: Type inference failed for: r13v40 */
        /* JADX WARN: Type inference failed for: r13v41 */
        /* JADX WARN: Type inference failed for: r13v48 */
        /* JADX WARN: Type inference failed for: r13v8 */
        /* JADX WARN: Type inference failed for: r14v12, types: [com.unity3d.ads.core.domain.AndroidLoad, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r14v14 */
        /* JADX WARN: Type inference failed for: r14v8 */
        /* JADX WARN: Type inference failed for: r15v2 */
        /* JADX WARN: Type inference failed for: r15v22, types: [int] */
        /* JADX WARN: Type inference failed for: r15v33 */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v13 */
        /* JADX WARN: Type inference failed for: r1v30 */
        /* JADX WARN: Type inference failed for: r1v32 */
        /* JADX WARN: Type inference failed for: r1v33 */
        /* JADX WARN: Type inference failed for: r1v39 */
        /* JADX WARN: Type inference failed for: r1v4, types: [long] */
        /* JADX WARN: Type inference failed for: r1v41 */
        /* JADX WARN: Type inference failed for: r1v67 */
        /* JADX WARN: Type inference failed for: r1v9 */
        /* JADX WARN: Type inference failed for: r21v16 */
        /* JADX WARN: Type inference failed for: r21v17 */
        /* JADX WARN: Type inference failed for: r21v18 */
        /* JADX WARN: Type inference failed for: r21v2 */
        /* JADX WARN: Type inference failed for: r21v20 */
        /* JADX WARN: Type inference failed for: r21v21 */
        /* JADX WARN: Type inference failed for: r21v22 */
        /* JADX WARN: Type inference failed for: r21v23 */
        /* JADX WARN: Type inference failed for: r21v24 */
        /* JADX WARN: Type inference failed for: r21v25 */
        /* JADX WARN: Type inference failed for: r21v26 */
        /* JADX WARN: Type inference failed for: r21v29 */
        /* JADX WARN: Type inference failed for: r21v30 */
        /* JADX WARN: Type inference failed for: r21v31 */
        /* JADX WARN: Type inference failed for: r21v32 */
        /* JADX WARN: Type inference failed for: r24v20 */
        /* JADX WARN: Type inference failed for: r24v3 */
        /* JADX WARN: Type inference failed for: r24v4, types: [com.unity3d.ads.core.domain.AndroidLoad] */
        /* JADX WARN: Type inference failed for: r26v0 */
        /* JADX WARN: Type inference failed for: r26v1 */
        /* JADX WARN: Type inference failed for: r26v10 */
        /* JADX WARN: Type inference failed for: r26v11 */
        /* JADX WARN: Type inference failed for: r26v12 */
        /* JADX WARN: Type inference failed for: r26v19 */
        /* JADX WARN: Type inference failed for: r26v2 */
        /* JADX WARN: Type inference failed for: r26v20 */
        /* JADX WARN: Type inference failed for: r26v21 */
        /* JADX WARN: Type inference failed for: r26v3 */
        /* JADX WARN: Type inference failed for: r26v5 */
        /* JADX WARN: Type inference failed for: r26v6 */
        /* JADX WARN: Type inference failed for: r26v7 */
        /* JADX WARN: Type inference failed for: r26v8, types: [long] */
        /* JADX WARN: Type inference failed for: r26v9 */
        /* JADX WARN: Type inference failed for: r6v0 */
        /* JADX WARN: Type inference failed for: r6v14 */
        /* JADX WARN: Type inference failed for: r6v15 */
        /* JADX WARN: Type inference failed for: r6v16 */
        /* JADX WARN: Type inference failed for: r6v18 */
        /* JADX WARN: Type inference failed for: r6v19 */
        /* JADX WARN: Type inference failed for: r6v21 */
        /* JADX WARN: Type inference failed for: r6v24 */
        /* JADX WARN: Type inference failed for: r6v25 */
        /* JADX WARN: Type inference failed for: r6v27 */
        /* JADX WARN: Type inference failed for: r6v28 */
        /* JADX WARN: Type inference failed for: r6v29 */
        /* JADX WARN: Type inference failed for: r6v30 */
        /* JADX WARN: Type inference failed for: r6v31 */
        /* JADX WARN: Type inference failed for: r6v33, types: [com.unity3d.ads.core.domain.AndroidLoad] */
        /* JADX WARN: Type inference failed for: r6v34, types: [com.unity3d.ads.core.domain.AndroidLoad] */
        /* JADX WARN: Type inference failed for: r6v36 */
        /* JADX WARN: Type inference failed for: r6v37 */
        /* JADX WARN: Type inference failed for: r6v39 */
        /* JADX WARN: Type inference failed for: r6v42 */
        /* JADX WARN: Type inference failed for: r6v44 */
        /* JADX WARN: Type inference failed for: r6v49 */
        /* JADX WARN: Type inference failed for: r6v5 */
        /* JADX WARN: Type inference failed for: r6v61 */
        /* JADX WARN: Type inference failed for: r6v62 */
        /* JADX WARN: Type inference failed for: r6v63 */
        /* JADX WARN: Type inference failed for: r6v64 */
        /* JADX WARN: Type inference failed for: r6v65 */
        /* JADX WARN: Type inference failed for: r6v8 */
        /* JADX WARN: Type inference failed for: r7v10 */
        /* JADX WARN: Type inference failed for: r7v15 */
        /* JADX WARN: Type inference failed for: r7v21 */
        /* JADX WARN: Type inference failed for: r7v22 */
        /* JADX WARN: Type inference failed for: r7v35 */
        /* JADX WARN: Type inference failed for: r7v36 */
        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            String str;
            String str2;
            AdObject adObject;
            DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType;
            ByteString byteString;
            ?? r15;
            int i4;
            String str3;
            Object objInvoke;
            int i10;
            bg.a aVar;
            AndroidLoad androidLoad;
            Context context;
            UnityAdsLoadOptions unityAdsLoadOptions;
            long j;
            long j10;
            int i11;
            int i12;
            AdObject adObject2;
            DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType2;
            Context context2;
            String str4;
            ByteString byteString2;
            Context context3;
            UnityAdsLoadOptions unityAdsLoadOptions2;
            ByteString byteString3;
            boolean z2;
            ?? r21;
            int i13;
            int i14;
            bg.a aVar2;
            long j11;
            Object objRequest$default;
            bg.a aVar3;
            AndroidLoad androidLoad2;
            Object objInvoke2;
            int i15;
            String str5;
            bg.a aVar4;
            AndroidLoad androidLoad3;
            int i16;
            UnityAdsLoadOptions unityAdsLoadOptions3;
            HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup;
            AdObject adObject3;
            ByteString byteString4;
            Context context4;
            DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType3;
            ?? r13;
            long j12;
            int i17;
            int i18;
            int i19;
            DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType4;
            String str6;
            ?? r26;
            bg.a aVar5;
            Context context5;
            ByteString byteString5;
            HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup2;
            AndroidLoad androidLoad4;
            Object objRequest$default2;
            bg.a aVar6;
            ByteString byteString6;
            ?? r10;
            ByteString byteString7;
            Object objInvoke3;
            ?? r27;
            bg.a aVar7;
            Object objI;
            ?? r24;
            DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType5;
            int i20;
            ?? r7;
            bg.a aVar8;
            Context context6;
            String str7;
            Throwable thB;
            ByteString errorTokenOrNull;
            UniversalResponseOuterClass.UniversalResponse universalResponse;
            AdPlayerConfigResponseOuterClass.AdPlayerConfigResponse adPlayerConfigResponse;
            AdResponseKt.Dsl dsl_create;
            String str8;
            ByteString adData;
            AdResponseOuterClass.AdResponse adResponse_build;
            ?? r11;
            DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType6;
            int i21;
            Context context7;
            ?? r14;
            ErrorOuterClass.PublicErrorCode errorCode;
            String loadErrorMsg;
            ?? r16;
            LoadResult failure;
            ?? r12;
            AndroidLoad androidLoad5;
            ?? r17;
            long jB;
            DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType7;
            ?? r28;
            UnityAdsLoadOptions unityAdsLoadOptions4;
            ByteString byteString8;
            HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup3;
            long j13;
            Object obj2;
            Object objI2;
            ?? r18;
            long j14;
            LoadResult loadResultHandleGatewayException;
            ?? r19;
            LoadResult failure2;
            ?? r20;
            AdObject ad2;
            ?? r22;
            bg.a aVar9;
            int i22;
            boolean z8;
            AnonymousClass2 anonymousClass2;
            ?? r23;
            bg.a aVar10;
            String str9;
            Throwable thB2;
            ByteString errorTokenOrNull2;
            long j15;
            long jB2;
            long j16;
            ?? r25;
            bg.a aVar11;
            bg.a aVar12;
            Context context8;
            ?? r110;
            AndroidLoad androidLoad6;
            Object obj3;
            AnonymousClass2 anonymousClass3 = this;
            String str10 = "getAdData(...)";
            bg.a aVar13 = bg.a.f2840a;
            int i23 = anonymousClass3.label;
            ?? r29 = 3;
            ?? r30 = 2;
            if (i23 != 0) {
                try {
                    if (i23 == 1) {
                        int i24 = anonymousClass3.I$2;
                        long j17 = anonymousClass3.J$0;
                        int i25 = anonymousClass3.I$1;
                        int i26 = anonymousClass3.I$0;
                        AdObject adObject4 = (AdObject) anonymousClass3.L$7;
                        DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType8 = (DiagnosticEventRequestOuterClass.DiagnosticAdType) anonymousClass3.L$6;
                        Context context9 = (Context) anonymousClass3.L$4;
                        UnityAdsLoadOptions unityAdsLoadOptions5 = (UnityAdsLoadOptions) anonymousClass3.L$3;
                        String str11 = (String) anonymousClass3.L$2;
                        ByteString byteString9 = (ByteString) anonymousClass3.L$1;
                        AndroidLoad androidLoad7 = (AndroidLoad) anonymousClass3.L$0;
                        n5.y(obj);
                        str = "native_load_config_failure_time";
                        str2 = "native_load_config_success_time";
                        adObject = adObject4;
                        diagnosticAdType = diagnosticAdType8;
                        byteString = byteString9;
                        r15 = i24;
                        i4 = i26;
                        str3 = str11;
                        objInvoke = obj;
                        i10 = i25;
                        aVar = aVar13;
                        androidLoad = androidLoad7;
                        context = context9;
                        unityAdsLoadOptions = unityAdsLoadOptions5;
                        j = j17;
                        try {
                            UniversalRequestOuterClass.UniversalRequest universalRequest = (UniversalRequestOuterClass.UniversalRequest) objInvoke;
                            RequestPolicy requestPolicyInvoke = androidLoad.getRequestPolicy.invoke();
                            byteString3 = byteString;
                            jB2 = tg.d.b();
                            try {
                                GatewayClient gatewayClient = androidLoad.gatewayClient;
                                OperationType operationType = OperationType.LOAD;
                                anonymousClass3.L$0 = androidLoad;
                                aVar12 = aVar;
                                try {
                                    anonymousClass3.L$1 = byteString3;
                                    anonymousClass3.L$2 = str3;
                                    anonymousClass3.L$3 = unityAdsLoadOptions;
                                    anonymousClass3.L$4 = context;
                                    anonymousClass3.L$5 = diagnosticAdType;
                                    anonymousClass3.L$6 = adObject;
                                    context8 = context;
                                    try {
                                        anonymousClass3.L$7 = null;
                                        anonymousClass3.I$0 = i4;
                                        anonymousClass3.I$1 = i10;
                                        anonymousClass3.J$0 = j;
                                        anonymousClass3.I$2 = r15;
                                        anonymousClass3.J$1 = jB2;
                                        anonymousClass3.label = 2;
                                        j16 = jB2;
                                        unityAdsLoadOptions2 = unityAdsLoadOptions;
                                        r25 = r15;
                                        aVar11 = aVar12;
                                        context3 = context8;
                                        byteString3 = byteString3;
                                        str4 = str3;
                                        z2 = true;
                                        try {
                                            objRequest$default = GatewayClient.DefaultImpls.request$default(gatewayClient, null, universalRequest, requestPolicyInvoke, operationType, anonymousClass3, 1, null);
                                            if (objRequest$default == aVar11) {
                                                return aVar11;
                                            }
                                            i12 = i10;
                                            j15 = j;
                                            i11 = r25 == true ? 1 : 0;
                                            byteString2 = byteString3;
                                            context2 = context3;
                                            j10 = j16;
                                            adObject2 = adObject;
                                            diagnosticAdType2 = diagnosticAdType;
                                            androidLoad2 = androidLoad;
                                            aVar3 = aVar11;
                                            objI2 = (UniversalResponseOuterClass.UniversalResponse) objRequest$default;
                                            byteString3 = byteString2;
                                            r23 = i11;
                                            i13 = i12;
                                            i14 = i4;
                                            j14 = j15;
                                            r18 = androidLoad2;
                                            aVar10 = aVar3;
                                            AdObject adObject5 = adObject2;
                                            long jB3 = tg.f.b(j10);
                                            SendDiagnosticEvent sendDiagnosticEvent = ((AndroidLoad) r18).sendDiagnosticEvent;
                                            if (objI2 instanceof vf.h) {
                                                str9 = str;
                                            } else {
                                                str9 = str2;
                                            }
                                            Double d10 = new Double(tg.a.g(jB3, tg.c.MILLISECONDS));
                                            thB2 = vf.i.b(objI2);
                                            if (thB2 != null) {
                                                errorTokenOrNull2 = ErrorExtensionsKt.getErrorTokenOrNull(thB2);
                                            } else {
                                                errorTokenOrNull2 = null;
                                            }
                                            SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, str9, d10, (Map) null, (Map) null, adObject5, (Integer) null, errorTokenOrNull2, (MediationInfo) null, 172, (Object) null);
                                            n5.y(objI2);
                                            adResponse_build = ((UniversalResponseOuterClass.UniversalResponse) objI2).getPayload().getAdResponse();
                                            DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType9 = diagnosticAdType2;
                                            i21 = i14;
                                            context7 = context2;
                                            r14 = r18;
                                            r11 = j14;
                                            diagnosticAdType6 = diagnosticAdType9;
                                            byteString7 = byteString3;
                                            aVar9 = aVar10;
                                            r22 = r23;
                                            i22 = i13;
                                            UnityAdsLoadOptions unityAdsLoadOptions6 = unityAdsLoadOptions2;
                                            AdResponseOuterClass.AdResponse adResponse = adResponse_build;
                                            HandleGatewayAdResponse handleGatewayAdResponse = ((AndroidLoad) r14).handleGatewayAdResponse;
                                            m.c(adResponse);
                                            if (r22 != 0) {
                                                z8 = z2;
                                            } else {
                                                z8 = false;
                                            }
                                            anonymousClass3.L$0 = r14;
                                            anonymousClass3.L$1 = byteString7;
                                            anonymousClass3.L$2 = null;
                                            anonymousClass3.L$3 = null;
                                            anonymousClass3.L$4 = null;
                                            anonymousClass3.L$5 = null;
                                            anonymousClass3.L$6 = null;
                                            anonymousClass3.L$7 = null;
                                            anonymousClass3.L$8 = null;
                                            anonymousClass3.I$0 = i21;
                                            anonymousClass3.I$1 = i22;
                                            anonymousClass3.J$0 = r11;
                                            anonymousClass3.label = 5;
                                            anonymousClass2 = anonymousClass3;
                                            objInvoke3 = handleGatewayAdResponse.invoke(unityAdsLoadOptions6, byteString7, adResponse, context7, str4, diagnosticAdType6, z8, false, anonymousClass2);
                                            anonymousClass3 = anonymousClass2;
                                            if (objInvoke3 == aVar9) {
                                                return aVar9;
                                            }
                                            i13 = i22;
                                            i14 = i21;
                                            r30 = r14;
                                            r10 = r11;
                                            loadResultHandleGatewayException = (LoadResult) objInvoke3;
                                            if (loadResultHandleGatewayException instanceof LoadResult.Success) {
                                                ad2 = ((AndroidLoad) r30).adRepository.getAd(byteString7);
                                                if (ad2 == null) {
                                                    loadResultHandleGatewayException = new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED, LoadResult.MSG_AD_OBJECT, null, "ad_object_not_found", null, null, 52, null);
                                                } else {
                                                    loadResultHandleGatewayException = new LoadResult.Success(ad2);
                                                }
                                            } else if (!(loadResultHandleGatewayException instanceof LoadResult.Failure)) {
                                                throw new bb.m(false);
                                            }
                                            r19 = r10;
                                            failure2 = loadResultHandleGatewayException;
                                            i10 = i13;
                                            r20 = i14;
                                            r110 = r19;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            i14 = i4;
                                            r30 = androidLoad;
                                            i13 = i10;
                                            j10 = j16;
                                            adObject2 = adObject;
                                            j11 = j;
                                            aVar2 = aVar11;
                                            r21 = r25;
                                            objI2 = n5.i(th);
                                            r18 = r30;
                                            j14 = j11;
                                            context2 = context3;
                                            diagnosticAdType2 = diagnosticAdType;
                                            aVar10 = aVar2;
                                            r23 = r21;
                                            AdObject adObject6 = adObject2;
                                            long jB4 = tg.f.b(j10);
                                            SendDiagnosticEvent sendDiagnosticEvent2 = ((AndroidLoad) r18).sendDiagnosticEvent;
                                            if (objI2 instanceof vf.h) {
                                                str9 = str2;
                                            } else {
                                                str9 = str;
                                            }
                                            Double d11 = new Double(tg.a.g(jB4, tg.c.MILLISECONDS));
                                            thB2 = vf.i.b(objI2);
                                            if (thB2 != null) {
                                                errorTokenOrNull2 = ErrorExtensionsKt.getErrorTokenOrNull(thB2);
                                            } else {
                                                errorTokenOrNull2 = null;
                                            }
                                            SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent2, str9, d11, (Map) null, (Map) null, adObject6, (Integer) null, errorTokenOrNull2, (MediationInfo) null, 172, (Object) null);
                                            n5.y(objI2);
                                            adResponse_build = ((UniversalResponseOuterClass.UniversalResponse) objI2).getPayload().getAdResponse();
                                            DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType10 = diagnosticAdType2;
                                            i21 = i14;
                                            context7 = context2;
                                            r14 = r18;
                                            r11 = j14;
                                            diagnosticAdType6 = diagnosticAdType10;
                                            byteString7 = byteString3;
                                            aVar9 = aVar10;
                                            r22 = r23;
                                            i22 = i13;
                                            UnityAdsLoadOptions unityAdsLoadOptions7 = unityAdsLoadOptions2;
                                            AdResponseOuterClass.AdResponse adResponse2 = adResponse_build;
                                            HandleGatewayAdResponse handleGatewayAdResponse2 = ((AndroidLoad) r14).handleGatewayAdResponse;
                                            m.c(adResponse2);
                                            if (r22 != 0) {
                                                z8 = z2;
                                            } else {
                                                z8 = false;
                                            }
                                            anonymousClass3.L$0 = r14;
                                            anonymousClass3.L$1 = byteString7;
                                            anonymousClass3.L$2 = null;
                                            anonymousClass3.L$3 = null;
                                            anonymousClass3.L$4 = null;
                                            anonymousClass3.L$5 = null;
                                            anonymousClass3.L$6 = null;
                                            anonymousClass3.L$7 = null;
                                            anonymousClass3.L$8 = null;
                                            anonymousClass3.I$0 = i21;
                                            anonymousClass3.I$1 = i22;
                                            anonymousClass3.J$0 = r11;
                                            anonymousClass3.label = 5;
                                            anonymousClass2 = anonymousClass3;
                                            objInvoke3 = handleGatewayAdResponse2.invoke(unityAdsLoadOptions7, byteString7, adResponse2, context7, str4, diagnosticAdType6, z8, false, anonymousClass2);
                                            anonymousClass3 = anonymousClass2;
                                            if (objInvoke3 == aVar9) {
                                                return aVar9;
                                            }
                                            i13 = i22;
                                            i14 = i21;
                                            r30 = r14;
                                            r10 = r11;
                                            loadResultHandleGatewayException = (LoadResult) objInvoke3;
                                            if (loadResultHandleGatewayException instanceof LoadResult.Success) {
                                                ad2 = ((AndroidLoad) r30).adRepository.getAd(byteString7);
                                                if (ad2 == null) {
                                                    loadResultHandleGatewayException = new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED, LoadResult.MSG_AD_OBJECT, null, "ad_object_not_found", null, null, 52, null);
                                                } else {
                                                    loadResultHandleGatewayException = new LoadResult.Success(ad2);
                                                }
                                            } else if (!(loadResultHandleGatewayException instanceof LoadResult.Failure)) {
                                                throw new bb.m(false);
                                            }
                                            r19 = r10;
                                            failure2 = loadResultHandleGatewayException;
                                            i10 = i13;
                                            r20 = i14;
                                            r110 = r19;
                                            failure = failure2;
                                            r12 = r20;
                                            r16 = r110;
                                            if (r12 == 0) {
                                                anonymousClass3.this$0.sessionRepository.setLastLoadLatency((int) com.google.android.recaptcha.internal.a.b(r16));
                                                if (failure instanceof LoadResult.Success) {
                                                    anonymousClass3.this$0.sessionRepository.incrementSuccessCount();
                                                } else {
                                                    if (failure instanceof LoadResult.Failure) {
                                                        throw new bb.m(false);
                                                    }
                                                    anonymousClass3.this$0.sessionRepository.incrementAllErrorsCount();
                                                    if (anonymousClass3.this$0.isCachePhaseFailure((LoadResult.Failure) failure)) {
                                                        anonymousClass3.this$0.sessionRepository.incrementCacheTimeoutErrorsCount();
                                                    }
                                                }
                                            }
                                            return failure;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        unityAdsLoadOptions2 = unityAdsLoadOptions;
                                        str4 = str3;
                                        j16 = jB2;
                                        r25 = r15;
                                        context3 = context8;
                                        aVar11 = aVar12;
                                        z2 = true;
                                        byteString3 = byteString3;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    context3 = context;
                                    unityAdsLoadOptions2 = unityAdsLoadOptions;
                                    byteString3 = byteString3;
                                    str4 = str3;
                                    j16 = jB2;
                                    r25 = r15;
                                    aVar11 = aVar12;
                                    z2 = true;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                context3 = context;
                                unityAdsLoadOptions2 = unityAdsLoadOptions;
                                str4 = str3;
                                j16 = jB2;
                                r25 = r15;
                                z2 = true;
                                aVar11 = aVar;
                            }
                        } catch (UnityAdsNetworkException e10) {
                            e = e10;
                            i14 = i4;
                            obj2 = androidLoad;
                            j13 = j;
                            r30 = obj2;
                            j11 = j13;
                            i13 = i10;
                            r29 = j11;
                            loadResultHandleGatewayException = r30.handleGatewayException(e);
                            r19 = r29;
                            failure2 = loadResultHandleGatewayException;
                            i10 = i13;
                            r20 = i14;
                            r110 = r19;
                            failure = failure2;
                            r12 = r20;
                            r16 = r110;
                            if (r12 == 0) {
                                anonymousClass3.this$0.sessionRepository.setLastLoadLatency((int) com.google.android.recaptcha.internal.a.b(r16));
                                if (failure instanceof LoadResult.Success) {
                                    anonymousClass3.this$0.sessionRepository.incrementSuccessCount();
                                } else {
                                    if (failure instanceof LoadResult.Failure) {
                                        throw new bb.m(false);
                                    }
                                    anonymousClass3.this$0.sessionRepository.incrementAllErrorsCount();
                                    if (anonymousClass3.this$0.isCachePhaseFailure((LoadResult.Failure) failure)) {
                                        anonymousClass3.this$0.sessionRepository.incrementCacheTimeoutErrorsCount();
                                    }
                                }
                            }
                            return failure;
                        }
                    } else if (i23 == 2) {
                        j10 = anonymousClass3.J$1;
                        i11 = anonymousClass3.I$2;
                        long j18 = anonymousClass3.J$0;
                        i12 = anonymousClass3.I$1;
                        i4 = anonymousClass3.I$0;
                        adObject2 = (AdObject) anonymousClass3.L$6;
                        diagnosticAdType2 = (DiagnosticEventRequestOuterClass.DiagnosticAdType) anonymousClass3.L$5;
                        context2 = (Context) anonymousClass3.L$4;
                        UnityAdsLoadOptions unityAdsLoadOptions8 = (UnityAdsLoadOptions) anonymousClass3.L$3;
                        str4 = (String) anonymousClass3.L$2;
                        byteString2 = (ByteString) anonymousClass3.L$1;
                        AndroidLoad androidLoad8 = (AndroidLoad) anonymousClass3.L$0;
                        try {
                            n5.y(obj);
                            objRequest$default = obj;
                            str = "native_load_config_failure_time";
                            unityAdsLoadOptions2 = unityAdsLoadOptions8;
                            z2 = true;
                            aVar3 = aVar13;
                            androidLoad2 = androidLoad8;
                            str2 = "native_load_config_success_time";
                            j15 = j18;
                            try {
                                objI2 = (UniversalResponseOuterClass.UniversalResponse) objRequest$default;
                                byteString3 = byteString2;
                                r23 = i11;
                                i13 = i12;
                                i14 = i4;
                                j14 = j15;
                                r18 = androidLoad2;
                                aVar10 = aVar3;
                            } catch (Throwable th6) {
                                th = th6;
                                diagnosticAdType = diagnosticAdType2;
                                context3 = context2;
                                byteString3 = byteString2;
                                r21 = i11;
                                i13 = i12;
                                j11 = j15;
                                i14 = i4;
                                r30 = androidLoad2;
                                aVar2 = aVar3;
                                try {
                                    objI2 = n5.i(th);
                                    r18 = r30;
                                    j14 = j11;
                                    context2 = context3;
                                    diagnosticAdType2 = diagnosticAdType;
                                    aVar10 = aVar2;
                                    r23 = r21;
                                } catch (UnityAdsNetworkException e11) {
                                    e = e11;
                                    r29 = j11;
                                    loadResultHandleGatewayException = r30.handleGatewayException(e);
                                    r19 = r29;
                                    failure2 = loadResultHandleGatewayException;
                                    i10 = i13;
                                    r20 = i14;
                                    r110 = r19;
                                    failure = failure2;
                                    r12 = r20;
                                    r16 = r110;
                                    if (r12 == 0) {
                                        anonymousClass3.this$0.sessionRepository.setLastLoadLatency((int) com.google.android.recaptcha.internal.a.b(r16));
                                        if (failure instanceof LoadResult.Success) {
                                            anonymousClass3.this$0.sessionRepository.incrementSuccessCount();
                                        } else {
                                            if (failure instanceof LoadResult.Failure) {
                                                throw new bb.m(false);
                                            }
                                            anonymousClass3.this$0.sessionRepository.incrementAllErrorsCount();
                                            if (anonymousClass3.this$0.isCachePhaseFailure((LoadResult.Failure) failure)) {
                                                anonymousClass3.this$0.sessionRepository.incrementCacheTimeoutErrorsCount();
                                            }
                                        }
                                    }
                                    return failure;
                                }
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            str = "native_load_config_failure_time";
                            context3 = context2;
                            unityAdsLoadOptions2 = unityAdsLoadOptions8;
                            byteString3 = byteString2;
                            z2 = true;
                            r21 = i11;
                            i13 = i12;
                            i14 = i4;
                            aVar2 = aVar13;
                            str2 = "native_load_config_success_time";
                            diagnosticAdType = diagnosticAdType2;
                            j11 = j18;
                            r30 = androidLoad8;
                            objI2 = n5.i(th);
                            r18 = r30;
                            j14 = j11;
                            context2 = context3;
                            diagnosticAdType2 = diagnosticAdType;
                            aVar10 = aVar2;
                            r23 = r21;
                            AdObject adObject7 = adObject2;
                            long jB5 = tg.f.b(j10);
                            SendDiagnosticEvent sendDiagnosticEvent3 = ((AndroidLoad) r18).sendDiagnosticEvent;
                            if (objI2 instanceof vf.h) {
                                str9 = str2;
                            } else {
                                str9 = str;
                            }
                            Double d12 = new Double(tg.a.g(jB5, tg.c.MILLISECONDS));
                            thB2 = vf.i.b(objI2);
                            if (thB2 != null) {
                                errorTokenOrNull2 = ErrorExtensionsKt.getErrorTokenOrNull(thB2);
                            } else {
                                errorTokenOrNull2 = null;
                            }
                            SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent3, str9, d12, (Map) null, (Map) null, adObject7, (Integer) null, errorTokenOrNull2, (MediationInfo) null, 172, (Object) null);
                            n5.y(objI2);
                            adResponse_build = ((UniversalResponseOuterClass.UniversalResponse) objI2).getPayload().getAdResponse();
                            DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType11 = diagnosticAdType2;
                            i21 = i14;
                            context7 = context2;
                            r14 = r18;
                            r11 = j14;
                            diagnosticAdType6 = diagnosticAdType11;
                            byteString7 = byteString3;
                            aVar9 = aVar10;
                            r22 = r23;
                            i22 = i13;
                            UnityAdsLoadOptions unityAdsLoadOptions9 = unityAdsLoadOptions2;
                            AdResponseOuterClass.AdResponse adResponse3 = adResponse_build;
                            HandleGatewayAdResponse handleGatewayAdResponse3 = ((AndroidLoad) r14).handleGatewayAdResponse;
                            m.c(adResponse3);
                            if (r22 != 0) {
                                z8 = z2;
                            } else {
                                z8 = false;
                            }
                            anonymousClass3.L$0 = r14;
                            anonymousClass3.L$1 = byteString7;
                            anonymousClass3.L$2 = null;
                            anonymousClass3.L$3 = null;
                            anonymousClass3.L$4 = null;
                            anonymousClass3.L$5 = null;
                            anonymousClass3.L$6 = null;
                            anonymousClass3.L$7 = null;
                            anonymousClass3.L$8 = null;
                            anonymousClass3.I$0 = i21;
                            anonymousClass3.I$1 = i22;
                            anonymousClass3.J$0 = r11;
                            anonymousClass3.label = 5;
                            anonymousClass2 = anonymousClass3;
                            objInvoke3 = handleGatewayAdResponse3.invoke(unityAdsLoadOptions9, byteString7, adResponse3, context7, str4, diagnosticAdType6, z8, false, anonymousClass2);
                            anonymousClass3 = anonymousClass2;
                            if (objInvoke3 == aVar9) {
                                return aVar9;
                            }
                            i13 = i22;
                            i14 = i21;
                            r30 = r14;
                            r10 = r11;
                            loadResultHandleGatewayException = (LoadResult) objInvoke3;
                            if (loadResultHandleGatewayException instanceof LoadResult.Success) {
                                ad2 = ((AndroidLoad) r30).adRepository.getAd(byteString7);
                                if (ad2 == null) {
                                    loadResultHandleGatewayException = new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED, LoadResult.MSG_AD_OBJECT, null, "ad_object_not_found", null, null, 52, null);
                                } else {
                                    loadResultHandleGatewayException = new LoadResult.Success(ad2);
                                }
                            } else if (!(loadResultHandleGatewayException instanceof LoadResult.Failure)) {
                                throw new bb.m(false);
                            }
                            r19 = r10;
                            failure2 = loadResultHandleGatewayException;
                            i10 = i13;
                            r20 = i14;
                            r110 = r19;
                            failure = failure2;
                            r12 = r20;
                            r16 = r110;
                            if (r12 == 0) {
                                anonymousClass3.this$0.sessionRepository.setLastLoadLatency((int) com.google.android.recaptcha.internal.a.b(r16));
                                if (failure instanceof LoadResult.Success) {
                                    anonymousClass3.this$0.sessionRepository.incrementSuccessCount();
                                } else {
                                    if (failure instanceof LoadResult.Failure) {
                                        throw new bb.m(false);
                                    }
                                    anonymousClass3.this$0.sessionRepository.incrementAllErrorsCount();
                                    if (anonymousClass3.this$0.isCachePhaseFailure((LoadResult.Failure) failure)) {
                                        anonymousClass3.this$0.sessionRepository.incrementCacheTimeoutErrorsCount();
                                    }
                                }
                            }
                            return failure;
                        }
                        AdObject adObject8 = adObject2;
                        try {
                            long jB6 = tg.f.b(j10);
                            SendDiagnosticEvent sendDiagnosticEvent4 = ((AndroidLoad) r18).sendDiagnosticEvent;
                            if (objI2 instanceof vf.h) {
                                str9 = str2;
                            } else {
                                str9 = str;
                            }
                            Double d13 = new Double(tg.a.g(jB6, tg.c.MILLISECONDS));
                            thB2 = vf.i.b(objI2);
                            if (thB2 != null) {
                                errorTokenOrNull2 = ErrorExtensionsKt.getErrorTokenOrNull(thB2);
                            } else {
                                errorTokenOrNull2 = null;
                            }
                            SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent4, str9, d13, (Map) null, (Map) null, adObject8, (Integer) null, errorTokenOrNull2, (MediationInfo) null, 172, (Object) null);
                            n5.y(objI2);
                            adResponse_build = ((UniversalResponseOuterClass.UniversalResponse) objI2).getPayload().getAdResponse();
                            DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType12 = diagnosticAdType2;
                            i21 = i14;
                            context7 = context2;
                            r14 = r18;
                            r11 = j14;
                            diagnosticAdType6 = diagnosticAdType12;
                            byteString7 = byteString3;
                            aVar9 = aVar10;
                            r22 = r23;
                            i22 = i13;
                            UnityAdsLoadOptions unityAdsLoadOptions10 = unityAdsLoadOptions2;
                            AdResponseOuterClass.AdResponse adResponse4 = adResponse_build;
                            HandleGatewayAdResponse handleGatewayAdResponse4 = ((AndroidLoad) r14).handleGatewayAdResponse;
                            m.c(adResponse4);
                            if (r22 != 0) {
                                z8 = z2;
                            } else {
                                z8 = false;
                            }
                            anonymousClass3.L$0 = r14;
                            anonymousClass3.L$1 = byteString7;
                            anonymousClass3.L$2 = null;
                            anonymousClass3.L$3 = null;
                            anonymousClass3.L$4 = null;
                            anonymousClass3.L$5 = null;
                            anonymousClass3.L$6 = null;
                            anonymousClass3.L$7 = null;
                            anonymousClass3.L$8 = null;
                            anonymousClass3.I$0 = i21;
                            anonymousClass3.I$1 = i22;
                            anonymousClass3.J$0 = r11;
                            anonymousClass3.label = 5;
                            anonymousClass2 = anonymousClass3;
                            objInvoke3 = handleGatewayAdResponse4.invoke(unityAdsLoadOptions10, byteString7, adResponse4, context7, str4, diagnosticAdType6, z8, false, anonymousClass2);
                            anonymousClass3 = anonymousClass2;
                            if (objInvoke3 == aVar9) {
                                return aVar9;
                            }
                            i13 = i22;
                            i14 = i21;
                            r30 = r14;
                            r10 = r11;
                            loadResultHandleGatewayException = (LoadResult) objInvoke3;
                            if (loadResultHandleGatewayException instanceof LoadResult.Success) {
                                ad2 = ((AndroidLoad) r30).adRepository.getAd(byteString7);
                                if (ad2 == null) {
                                    loadResultHandleGatewayException = new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED, LoadResult.MSG_AD_OBJECT, null, "ad_object_not_found", null, null, 52, null);
                                } else {
                                    loadResultHandleGatewayException = new LoadResult.Success(ad2);
                                }
                            } else if (!(loadResultHandleGatewayException instanceof LoadResult.Failure)) {
                                throw new bb.m(false);
                            }
                            r19 = r10;
                            failure2 = loadResultHandleGatewayException;
                            i10 = i13;
                            r20 = i14;
                            r110 = r19;
                        } catch (UnityAdsNetworkException e12) {
                            e = e12;
                            r29 = j14;
                            r30 = r18;
                            loadResultHandleGatewayException = r30.handleGatewayException(e);
                            r19 = r29;
                            failure2 = loadResultHandleGatewayException;
                            i10 = i13;
                            r20 = i14;
                            r110 = r19;
                            failure = failure2;
                            r12 = r20;
                            r16 = r110;
                            if (r12 == 0) {
                                anonymousClass3.this$0.sessionRepository.setLastLoadLatency((int) com.google.android.recaptcha.internal.a.b(r16));
                                if (failure instanceof LoadResult.Success) {
                                    anonymousClass3.this$0.sessionRepository.incrementSuccessCount();
                                } else {
                                    if (failure instanceof LoadResult.Failure) {
                                        throw new bb.m(false);
                                    }
                                    anonymousClass3.this$0.sessionRepository.incrementAllErrorsCount();
                                    if (anonymousClass3.this$0.isCachePhaseFailure((LoadResult.Failure) failure)) {
                                        anonymousClass3.this$0.sessionRepository.incrementCacheTimeoutErrorsCount();
                                    }
                                }
                            }
                            return failure;
                        }
                    } else if (i23 != 3) {
                        try {
                            if (i23 == 4) {
                                j12 = anonymousClass3.J$1;
                                i17 = anonymousClass3.I$2;
                                long j19 = anonymousClass3.J$0;
                                i18 = anonymousClass3.I$1;
                                i19 = anonymousClass3.I$0;
                                AdObject adObject9 = (AdObject) anonymousClass3.L$7;
                                diagnosticAdType4 = (DiagnosticEventRequestOuterClass.DiagnosticAdType) anonymousClass3.L$6;
                                Context context10 = (Context) anonymousClass3.L$5;
                                unityAdsLoadOptions2 = (UnityAdsLoadOptions) anonymousClass3.L$4;
                                str6 = (String) anonymousClass3.L$3;
                                ByteString byteString10 = (ByteString) anonymousClass3.L$2;
                                HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup4 = (HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup) anonymousClass3.L$1;
                                AndroidLoad androidLoad9 = (AndroidLoad) anonymousClass3.L$0;
                                try {
                                    try {
                                        n5.y(obj);
                                        objRequest$default2 = obj;
                                        str = "native_load_config_failure_time";
                                        aVar6 = aVar13;
                                        z2 = true;
                                        context5 = context10;
                                        headerBiddingAdMarkup2 = headerBiddingAdMarkup4;
                                        str10 = "getAdData(...)";
                                        byteString6 = byteString10;
                                        str2 = "native_load_config_success_time";
                                        adObject3 = adObject9;
                                        r17 = j19;
                                        androidLoad5 = androidLoad9;
                                        try {
                                            objI = (UniversalResponseOuterClass.UniversalResponse) objRequest$default2;
                                            String str12 = str6;
                                            i20 = i17;
                                            i13 = i18;
                                            i14 = i19;
                                            diagnosticAdType5 = diagnosticAdType4;
                                            str4 = str12;
                                            r7 = r17;
                                            aVar8 = aVar6;
                                            r24 = androidLoad5;
                                        } catch (Throwable th8) {
                                            th = th8;
                                            r26 = r17;
                                            byteString5 = byteString6;
                                            androidLoad4 = androidLoad5;
                                            aVar5 = aVar6;
                                            i16 = i17;
                                            i13 = i18;
                                            i14 = i19;
                                            r30 = androidLoad4;
                                            aVar7 = aVar5;
                                            r27 = r26;
                                            try {
                                                objI = n5.i(th);
                                                r24 = r30;
                                                diagnosticAdType5 = diagnosticAdType4;
                                                str4 = str6;
                                                i20 = i16;
                                                byteString6 = byteString5;
                                                r7 = r27;
                                                aVar8 = aVar7;
                                            } catch (UnityAdsNetworkException e13) {
                                                e = e13;
                                                r29 = r27;
                                                loadResultHandleGatewayException = r30.handleGatewayException(e);
                                                r19 = r29;
                                                failure2 = loadResultHandleGatewayException;
                                                i10 = i13;
                                                r20 = i14;
                                                r110 = r19;
                                                failure = failure2;
                                                r12 = r20;
                                                r16 = r110;
                                                if (r12 == 0) {
                                                    anonymousClass3.this$0.sessionRepository.setLastLoadLatency((int) com.google.android.recaptcha.internal.a.b(r16));
                                                    if (failure instanceof LoadResult.Success) {
                                                        anonymousClass3.this$0.sessionRepository.incrementSuccessCount();
                                                    } else {
                                                        if (failure instanceof LoadResult.Failure) {
                                                            throw new bb.m(false);
                                                        }
                                                        anonymousClass3.this$0.sessionRepository.incrementAllErrorsCount();
                                                        if (anonymousClass3.this$0.isCachePhaseFailure((LoadResult.Failure) failure)) {
                                                            anonymousClass3.this$0.sessionRepository.incrementCacheTimeoutErrorsCount();
                                                        }
                                                    }
                                                }
                                                return failure;
                                            }
                                        }
                                    } catch (Throwable th9) {
                                        th = th9;
                                        r26 = j19;
                                        str = "native_load_config_failure_time";
                                        aVar5 = aVar13;
                                        z2 = true;
                                        context5 = context10;
                                        byteString5 = byteString10;
                                        headerBiddingAdMarkup2 = headerBiddingAdMarkup4;
                                        androidLoad4 = androidLoad9;
                                        str10 = "getAdData(...)";
                                        str2 = "native_load_config_success_time";
                                        adObject3 = adObject9;
                                        i16 = i17;
                                        i13 = i18;
                                        i14 = i19;
                                        r30 = androidLoad4;
                                        aVar7 = aVar5;
                                        r27 = r26;
                                        objI = n5.i(th);
                                        r24 = r30;
                                        diagnosticAdType5 = diagnosticAdType4;
                                        str4 = str6;
                                        i20 = i16;
                                        byteString6 = byteString5;
                                        r7 = r27;
                                        aVar8 = aVar7;
                                        AdObject adObject10 = adObject3;
                                        context6 = context5;
                                        long jB7 = tg.f.b(j12);
                                        SendDiagnosticEvent sendDiagnosticEvent5 = ((AndroidLoad) r24).sendDiagnosticEvent;
                                        if (objI instanceof vf.h) {
                                            str7 = str;
                                        } else {
                                            str7 = str2;
                                        }
                                        Double d14 = new Double(tg.a.g(jB7, tg.c.MILLISECONDS));
                                        thB = vf.i.b(objI);
                                        if (thB != null) {
                                            errorTokenOrNull = ErrorExtensionsKt.getErrorTokenOrNull(thB);
                                        } else {
                                            errorTokenOrNull = null;
                                        }
                                        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent5, str7, d14, (Map) null, (Map) null, adObject10, (Integer) null, errorTokenOrNull, (MediationInfo) null, 172, (Object) null);
                                        n5.y(objI);
                                        universalResponse = (UniversalResponseOuterClass.UniversalResponse) objI;
                                        if (universalResponse.hasError()) {
                                            ErrorOuterClass.PublicErrorCode errorCode2 = universalResponse.getError().getErrorCode();
                                            m.e(errorCode2, "getErrorCode(...)");
                                            errorCode = universalResponse.getError().getErrorCode();
                                            if (errorCode != null) {
                                                loadErrorMsg = UnityAdsConstants.Messages.MSG_INTERNAL_ERROR;
                                            } else {
                                                loadErrorMsg = UnityAdsConstants.Messages.MSG_INTERNAL_ERROR;
                                            }
                                            String str13 = loadErrorMsg;
                                            String errorText = universalResponse.getError().getErrorText();
                                            ErrorOuterClass.Error error = universalResponse.getError();
                                            m.e(error, "getError(...)");
                                            i10 = i13;
                                            r16 = r7;
                                            failure = new LoadResult.Failure(errorCode2, str13, null, "gateway", errorText, ErrorExtensionsKt.getErrorTokenOrNull(error), 4, null);
                                            r12 = i14;
                                        } else {
                                            adPlayerConfigResponse = universalResponse.getPayload().getAdPlayerConfigResponse();
                                            AdResponseKt.Dsl.Companion companion = AdResponseKt.Dsl.Companion;
                                            AdResponseOuterClass.AdResponse.Builder builderNewBuilder = AdResponseOuterClass.AdResponse.newBuilder();
                                            m.e(builderNewBuilder, "newBuilder(...)");
                                            dsl_create = companion._create(builderNewBuilder);
                                            ByteString adData2 = headerBiddingAdMarkup2.getAdData();
                                            str8 = str10;
                                            m.e(adData2, str8);
                                            dsl_create.setAdData(adData2);
                                            dsl_create.setAdDataVersion(headerBiddingAdMarkup2.getAdDataVersion());
                                            ByteString trackingToken = adPlayerConfigResponse.getTrackingToken();
                                            m.e(trackingToken, "getTrackingToken(...)");
                                            dsl_create.setTrackingToken(trackingToken);
                                            ByteString impressionConfiguration = adPlayerConfigResponse.getImpressionConfiguration();
                                            m.e(impressionConfiguration, "getImpressionConfiguration(...)");
                                            dsl_create.setImpressionConfiguration(impressionConfiguration);
                                            dsl_create.setImpressionConfigurationVersion(adPlayerConfigResponse.getImpressionConfigurationVersion());
                                            WebviewConfiguration.WebViewConfiguration webviewConfiguration = adPlayerConfigResponse.getWebviewConfiguration();
                                            m.e(webviewConfiguration, "getWebviewConfiguration(...)");
                                            dsl_create.setWebviewConfiguration(webviewConfiguration);
                                            ByteString adDataRefreshToken = adPlayerConfigResponse.getAdDataRefreshToken();
                                            m.e(adDataRefreshToken, "getAdDataRefreshToken(...)");
                                            dsl_create.setAdDataRefreshToken(adDataRefreshToken);
                                            CampaignMetadataOuterClass.CampaignMetadata campaignMetadata = adPlayerConfigResponse.getCampaignMetadata();
                                            m.e(campaignMetadata, "getCampaignMetadata(...)");
                                            dsl_create.setCampaignMetadata(campaignMetadata);
                                            if (adPlayerConfigResponse.hasError()) {
                                                ErrorOuterClass.Error error2 = adPlayerConfigResponse.getError();
                                                m.e(error2, "getError(...)");
                                                dsl_create.setError(error2);
                                            }
                                            adData = adPlayerConfigResponse.getAdData();
                                            m.e(adData, str8);
                                            if (ByteStringsKt.isNotEmpty(adData)) {
                                                ByteString adData3 = adPlayerConfigResponse.getAdData();
                                                m.e(adData3, str8);
                                                dsl_create.setAdData(adData3);
                                                dsl_create.setAdDataVersion(adPlayerConfigResponse.getAdDataVersion());
                                            }
                                            adResponse_build = dsl_create._build();
                                            r11 = r7;
                                            byteString7 = byteString6;
                                            diagnosticAdType6 = diagnosticAdType5;
                                            i21 = i14;
                                            context7 = context6;
                                            r14 = r24;
                                            aVar9 = aVar8;
                                            r22 = i20;
                                            i22 = i13;
                                            UnityAdsLoadOptions unityAdsLoadOptions11 = unityAdsLoadOptions2;
                                            AdResponseOuterClass.AdResponse adResponse5 = adResponse_build;
                                            try {
                                                HandleGatewayAdResponse handleGatewayAdResponse5 = ((AndroidLoad) r14).handleGatewayAdResponse;
                                                m.c(adResponse5);
                                                if (r22 != 0) {
                                                    z8 = z2;
                                                } else {
                                                    z8 = false;
                                                }
                                                anonymousClass3.L$0 = r14;
                                                anonymousClass3.L$1 = byteString7;
                                                anonymousClass3.L$2 = null;
                                                anonymousClass3.L$3 = null;
                                                anonymousClass3.L$4 = null;
                                                anonymousClass3.L$5 = null;
                                                anonymousClass3.L$6 = null;
                                                anonymousClass3.L$7 = null;
                                                anonymousClass3.L$8 = null;
                                                anonymousClass3.I$0 = i21;
                                                anonymousClass3.I$1 = i22;
                                                anonymousClass3.J$0 = r11;
                                                anonymousClass3.label = 5;
                                                anonymousClass2 = anonymousClass3;
                                                try {
                                                    objInvoke3 = handleGatewayAdResponse5.invoke(unityAdsLoadOptions11, byteString7, adResponse5, context7, str4, diagnosticAdType6, z8, false, anonymousClass2);
                                                    anonymousClass3 = anonymousClass2;
                                                    if (objInvoke3 == aVar9) {
                                                        return aVar9;
                                                    }
                                                    i13 = i22;
                                                    i14 = i21;
                                                    r30 = r14;
                                                    r10 = r11;
                                                    loadResultHandleGatewayException = (LoadResult) objInvoke3;
                                                    if (loadResultHandleGatewayException instanceof LoadResult.Success) {
                                                        ad2 = ((AndroidLoad) r30).adRepository.getAd(byteString7);
                                                        if (ad2 == null) {
                                                            loadResultHandleGatewayException = new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED, LoadResult.MSG_AD_OBJECT, null, "ad_object_not_found", null, null, 52, null);
                                                        } else {
                                                            loadResultHandleGatewayException = new LoadResult.Success(ad2);
                                                        }
                                                    } else if (!(loadResultHandleGatewayException instanceof LoadResult.Failure)) {
                                                        throw new bb.m(false);
                                                    }
                                                    r19 = r10;
                                                    failure2 = loadResultHandleGatewayException;
                                                    i10 = i13;
                                                    r20 = i14;
                                                    r110 = r19;
                                                    failure = failure2;
                                                    r12 = r20;
                                                    r16 = r110;
                                                } catch (UnityAdsNetworkException e14) {
                                                    e = e14;
                                                    anonymousClass3 = anonymousClass2;
                                                    r29 = r11;
                                                    i13 = i22;
                                                    i14 = i21;
                                                    r30 = r14;
                                                    loadResultHandleGatewayException = r30.handleGatewayException(e);
                                                    r19 = r29;
                                                    failure2 = loadResultHandleGatewayException;
                                                    i10 = i13;
                                                    r20 = i14;
                                                    r110 = r19;
                                                    failure = failure2;
                                                    r12 = r20;
                                                    r16 = r110;
                                                    if (r12 == 0) {
                                                        anonymousClass3.this$0.sessionRepository.setLastLoadLatency((int) com.google.android.recaptcha.internal.a.b(r16));
                                                        if (failure instanceof LoadResult.Success) {
                                                            anonymousClass3.this$0.sessionRepository.incrementSuccessCount();
                                                        } else {
                                                            if (failure instanceof LoadResult.Failure) {
                                                                throw new bb.m(false);
                                                            }
                                                            anonymousClass3.this$0.sessionRepository.incrementAllErrorsCount();
                                                            if (anonymousClass3.this$0.isCachePhaseFailure((LoadResult.Failure) failure)) {
                                                                anonymousClass3.this$0.sessionRepository.incrementCacheTimeoutErrorsCount();
                                                            }
                                                        }
                                                    }
                                                    return failure;
                                                }
                                            } catch (UnityAdsNetworkException e15) {
                                                e = e15;
                                            }
                                        }
                                        if (r12 == 0) {
                                            anonymousClass3.this$0.sessionRepository.setLastLoadLatency((int) com.google.android.recaptcha.internal.a.b(r16));
                                            if (failure instanceof LoadResult.Success) {
                                                anonymousClass3.this$0.sessionRepository.incrementSuccessCount();
                                            } else {
                                                if (failure instanceof LoadResult.Failure) {
                                                    throw new bb.m(false);
                                                }
                                                anonymousClass3.this$0.sessionRepository.incrementAllErrorsCount();
                                                if (anonymousClass3.this$0.isCachePhaseFailure((LoadResult.Failure) failure)) {
                                                    anonymousClass3.this$0.sessionRepository.incrementCacheTimeoutErrorsCount();
                                                }
                                            }
                                        }
                                        return failure;
                                    }
                                    long jB8 = tg.f.b(j12);
                                    SendDiagnosticEvent sendDiagnosticEvent6 = ((AndroidLoad) r24).sendDiagnosticEvent;
                                    if (objI instanceof vf.h) {
                                        str7 = str2;
                                    } else {
                                        str7 = str;
                                    }
                                    Double d15 = new Double(tg.a.g(jB8, tg.c.MILLISECONDS));
                                    thB = vf.i.b(objI);
                                    if (thB != null) {
                                        errorTokenOrNull = ErrorExtensionsKt.getErrorTokenOrNull(thB);
                                    } else {
                                        errorTokenOrNull = null;
                                    }
                                    SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent6, str7, d15, (Map) null, (Map) null, adObject10, (Integer) null, errorTokenOrNull, (MediationInfo) null, 172, (Object) null);
                                    n5.y(objI);
                                    universalResponse = (UniversalResponseOuterClass.UniversalResponse) objI;
                                    if (universalResponse.hasError()) {
                                        ErrorOuterClass.PublicErrorCode errorCode3 = universalResponse.getError().getErrorCode();
                                        m.e(errorCode3, "getErrorCode(...)");
                                        errorCode = universalResponse.getError().getErrorCode();
                                        if (errorCode != null || (loadErrorMsg = UnityAdsErrorKt.getLoadErrorMsg(errorCode)) == null) {
                                            loadErrorMsg = UnityAdsConstants.Messages.MSG_INTERNAL_ERROR;
                                        }
                                        String str14 = loadErrorMsg;
                                        String errorText2 = universalResponse.getError().getErrorText();
                                        ErrorOuterClass.Error error3 = universalResponse.getError();
                                        m.e(error3, "getError(...)");
                                        i10 = i13;
                                        r16 = r7;
                                        failure = new LoadResult.Failure(errorCode3, str14, null, "gateway", errorText2, ErrorExtensionsKt.getErrorTokenOrNull(error3), 4, null);
                                        r12 = i14;
                                    } else {
                                        adPlayerConfigResponse = universalResponse.getPayload().getAdPlayerConfigResponse();
                                        AdResponseKt.Dsl.Companion companion2 = AdResponseKt.Dsl.Companion;
                                        AdResponseOuterClass.AdResponse.Builder builderNewBuilder2 = AdResponseOuterClass.AdResponse.newBuilder();
                                        m.e(builderNewBuilder2, "newBuilder(...)");
                                        dsl_create = companion2._create(builderNewBuilder2);
                                        ByteString adData4 = headerBiddingAdMarkup2.getAdData();
                                        str8 = str10;
                                        m.e(adData4, str8);
                                        dsl_create.setAdData(adData4);
                                        dsl_create.setAdDataVersion(headerBiddingAdMarkup2.getAdDataVersion());
                                        ByteString trackingToken2 = adPlayerConfigResponse.getTrackingToken();
                                        m.e(trackingToken2, "getTrackingToken(...)");
                                        dsl_create.setTrackingToken(trackingToken2);
                                        ByteString impressionConfiguration2 = adPlayerConfigResponse.getImpressionConfiguration();
                                        m.e(impressionConfiguration2, "getImpressionConfiguration(...)");
                                        dsl_create.setImpressionConfiguration(impressionConfiguration2);
                                        dsl_create.setImpressionConfigurationVersion(adPlayerConfigResponse.getImpressionConfigurationVersion());
                                        WebviewConfiguration.WebViewConfiguration webviewConfiguration2 = adPlayerConfigResponse.getWebviewConfiguration();
                                        m.e(webviewConfiguration2, "getWebviewConfiguration(...)");
                                        dsl_create.setWebviewConfiguration(webviewConfiguration2);
                                        ByteString adDataRefreshToken2 = adPlayerConfigResponse.getAdDataRefreshToken();
                                        m.e(adDataRefreshToken2, "getAdDataRefreshToken(...)");
                                        dsl_create.setAdDataRefreshToken(adDataRefreshToken2);
                                        CampaignMetadataOuterClass.CampaignMetadata campaignMetadata2 = adPlayerConfigResponse.getCampaignMetadata();
                                        m.e(campaignMetadata2, "getCampaignMetadata(...)");
                                        dsl_create.setCampaignMetadata(campaignMetadata2);
                                        if (adPlayerConfigResponse.hasError()) {
                                            ErrorOuterClass.Error error4 = adPlayerConfigResponse.getError();
                                            m.e(error4, "getError(...)");
                                            dsl_create.setError(error4);
                                        }
                                        adData = adPlayerConfigResponse.getAdData();
                                        m.e(adData, str8);
                                        if (ByteStringsKt.isNotEmpty(adData)) {
                                            ByteString adData5 = adPlayerConfigResponse.getAdData();
                                            m.e(adData5, str8);
                                            dsl_create.setAdData(adData5);
                                            dsl_create.setAdDataVersion(adPlayerConfigResponse.getAdDataVersion());
                                        }
                                        adResponse_build = dsl_create._build();
                                        r11 = r7;
                                        byteString7 = byteString6;
                                        diagnosticAdType6 = diagnosticAdType5;
                                        i21 = i14;
                                        context7 = context6;
                                        r14 = r24;
                                        aVar9 = aVar8;
                                        r22 = i20;
                                        i22 = i13;
                                        UnityAdsLoadOptions unityAdsLoadOptions12 = unityAdsLoadOptions2;
                                        AdResponseOuterClass.AdResponse adResponse6 = adResponse_build;
                                        HandleGatewayAdResponse handleGatewayAdResponse6 = ((AndroidLoad) r14).handleGatewayAdResponse;
                                        m.c(adResponse6);
                                        if (r22 != 0) {
                                            z8 = z2;
                                        } else {
                                            z8 = false;
                                        }
                                        anonymousClass3.L$0 = r14;
                                        anonymousClass3.L$1 = byteString7;
                                        anonymousClass3.L$2 = null;
                                        anonymousClass3.L$3 = null;
                                        anonymousClass3.L$4 = null;
                                        anonymousClass3.L$5 = null;
                                        anonymousClass3.L$6 = null;
                                        anonymousClass3.L$7 = null;
                                        anonymousClass3.L$8 = null;
                                        anonymousClass3.I$0 = i21;
                                        anonymousClass3.I$1 = i22;
                                        anonymousClass3.J$0 = r11;
                                        anonymousClass3.label = 5;
                                        anonymousClass2 = anonymousClass3;
                                        objInvoke3 = handleGatewayAdResponse6.invoke(unityAdsLoadOptions12, byteString7, adResponse6, context7, str4, diagnosticAdType6, z8, false, anonymousClass2);
                                        anonymousClass3 = anonymousClass2;
                                        if (objInvoke3 == aVar9) {
                                            return aVar9;
                                        }
                                        i13 = i22;
                                        i14 = i21;
                                        r30 = r14;
                                        r10 = r11;
                                    }
                                } catch (UnityAdsNetworkException e16) {
                                    e = e16;
                                    r29 = r7;
                                    r30 = r24;
                                    loadResultHandleGatewayException = r30.handleGatewayException(e);
                                    r19 = r29;
                                    failure2 = loadResultHandleGatewayException;
                                    i10 = i13;
                                    r20 = i14;
                                    r110 = r19;
                                    failure = failure2;
                                    r12 = r20;
                                    r16 = r110;
                                    if (r12 == 0) {
                                        anonymousClass3.this$0.sessionRepository.setLastLoadLatency((int) com.google.android.recaptcha.internal.a.b(r16));
                                        if (failure instanceof LoadResult.Success) {
                                            anonymousClass3.this$0.sessionRepository.incrementSuccessCount();
                                        } else {
                                            if (failure instanceof LoadResult.Failure) {
                                                throw new bb.m(false);
                                            }
                                            anonymousClass3.this$0.sessionRepository.incrementAllErrorsCount();
                                            if (anonymousClass3.this$0.isCachePhaseFailure((LoadResult.Failure) failure)) {
                                                anonymousClass3.this$0.sessionRepository.incrementCacheTimeoutErrorsCount();
                                            }
                                        }
                                    }
                                    return failure;
                                }
                                AdObject adObject11 = adObject3;
                                context6 = context5;
                                if (r12 == 0 && i10 == 0) {
                                    anonymousClass3.this$0.sessionRepository.setLastLoadLatency((int) com.google.android.recaptcha.internal.a.b(r16));
                                    if (failure instanceof LoadResult.Success) {
                                        anonymousClass3.this$0.sessionRepository.incrementSuccessCount();
                                    } else {
                                        if (failure instanceof LoadResult.Failure) {
                                            throw new bb.m(false);
                                        }
                                        anonymousClass3.this$0.sessionRepository.incrementAllErrorsCount();
                                        if (anonymousClass3.this$0.isCachePhaseFailure((LoadResult.Failure) failure)) {
                                            anonymousClass3.this$0.sessionRepository.incrementCacheTimeoutErrorsCount();
                                        }
                                    }
                                }
                                return failure;
                            }
                            if (i23 != 5) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            long j20 = anonymousClass3.J$0;
                            i13 = anonymousClass3.I$1;
                            i14 = anonymousClass3.I$0;
                            ByteString byteString11 = (ByteString) anonymousClass3.L$1;
                            AndroidLoad androidLoad10 = (AndroidLoad) anonymousClass3.L$0;
                            n5.y(obj);
                            r10 = j20;
                            byteString7 = byteString11;
                            objInvoke3 = obj;
                            r30 = androidLoad10;
                            loadResultHandleGatewayException = (LoadResult) objInvoke3;
                            if (loadResultHandleGatewayException instanceof LoadResult.Success) {
                                ad2 = ((AndroidLoad) r30).adRepository.getAd(byteString7);
                                if (ad2 == null) {
                                    loadResultHandleGatewayException = new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED, LoadResult.MSG_AD_OBJECT, null, "ad_object_not_found", null, null, 52, null);
                                } else {
                                    loadResultHandleGatewayException = new LoadResult.Success(ad2);
                                }
                            } else if (!(loadResultHandleGatewayException instanceof LoadResult.Failure)) {
                                throw new bb.m(false);
                            }
                            r19 = r10;
                        } catch (UnityAdsNetworkException e17) {
                            e = e17;
                            r29 = r10;
                            loadResultHandleGatewayException = r30.handleGatewayException(e);
                            r19 = r29;
                        }
                        failure2 = loadResultHandleGatewayException;
                        i10 = i13;
                        r20 = i14;
                        r110 = r19;
                    } else {
                        int i27 = anonymousClass3.I$2;
                        r29 = anonymousClass3.J$0;
                        i13 = anonymousClass3.I$1;
                        i14 = anonymousClass3.I$0;
                        AdObject adObject12 = (AdObject) anonymousClass3.L$8;
                        DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType13 = (DiagnosticEventRequestOuterClass.DiagnosticAdType) anonymousClass3.L$7;
                        Context context11 = (Context) anonymousClass3.L$5;
                        UnityAdsLoadOptions unityAdsLoadOptions13 = (UnityAdsLoadOptions) anonymousClass3.L$4;
                        String str15 = (String) anonymousClass3.L$3;
                        ByteString byteString12 = (ByteString) anonymousClass3.L$2;
                        HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup5 = (HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup) anonymousClass3.L$1;
                        AndroidLoad androidLoad11 = (AndroidLoad) anonymousClass3.L$0;
                        try {
                            n5.y(obj);
                            objInvoke2 = obj;
                            str = "native_load_config_failure_time";
                            z2 = true;
                            i15 = i14;
                            str5 = str15;
                            aVar4 = aVar13;
                            androidLoad3 = androidLoad11;
                            i16 = i27;
                            i10 = i13;
                            unityAdsLoadOptions3 = unityAdsLoadOptions13;
                            headerBiddingAdMarkup = headerBiddingAdMarkup5;
                            str2 = "native_load_config_success_time";
                            adObject3 = adObject12;
                            byteString4 = byteString12;
                            context4 = context11;
                            diagnosticAdType3 = diagnosticAdType13;
                            r13 = r29;
                            try {
                                UniversalRequestOuterClass.UniversalRequest universalRequest2 = (UniversalRequestOuterClass.UniversalRequest) objInvoke2;
                                RequestPolicy requestPolicyInvoke2 = androidLoad3.getRequestPolicy.invoke();
                                r27 = r13;
                                try {
                                    jB = tg.d.b();
                                    try {
                                        GatewayClient gatewayClient2 = androidLoad3.gatewayClient;
                                        OperationType operationType2 = OperationType.LOAD_HEADER_BIDDING;
                                        anonymousClass3.L$0 = androidLoad3;
                                        anonymousClass3.L$1 = headerBiddingAdMarkup;
                                        anonymousClass3.L$2 = byteString4;
                                        anonymousClass3.L$3 = str5;
                                        anonymousClass3.L$4 = unityAdsLoadOptions3;
                                        anonymousClass3.L$5 = context4;
                                        anonymousClass3.L$6 = diagnosticAdType3;
                                        anonymousClass3.L$7 = adObject3;
                                        diagnosticAdType7 = diagnosticAdType3;
                                        try {
                                            anonymousClass3.L$8 = null;
                                            anonymousClass3.I$0 = i15;
                                            anonymousClass3.I$1 = i10;
                                            context5 = context4;
                                            try {
                                                anonymousClass3.J$0 = r27;
                                                anonymousClass3.I$2 = i16;
                                                anonymousClass3.J$1 = jB;
                                                anonymousClass3.label = 4;
                                                r28 = r27;
                                                headerBiddingAdMarkup3 = headerBiddingAdMarkup;
                                                byteString8 = byteString4;
                                                str6 = str5;
                                                unityAdsLoadOptions4 = unityAdsLoadOptions3;
                                                try {
                                                    objRequest$default2 = GatewayClient.DefaultImpls.request$default(gatewayClient2, null, universalRequest2, requestPolicyInvoke2, operationType2, anonymousClass3, 1, null);
                                                    if (objRequest$default2 == aVar4) {
                                                        return aVar4;
                                                    }
                                                    i17 = i16;
                                                    i18 = i10;
                                                    j12 = jB;
                                                    byteString6 = byteString8;
                                                    unityAdsLoadOptions2 = unityAdsLoadOptions4;
                                                    r17 = r28;
                                                    i19 = i15;
                                                    androidLoad5 = androidLoad3;
                                                    headerBiddingAdMarkup2 = headerBiddingAdMarkup3;
                                                    diagnosticAdType4 = diagnosticAdType7;
                                                    aVar6 = aVar4;
                                                    objI = (UniversalResponseOuterClass.UniversalResponse) objRequest$default2;
                                                    String str16 = str6;
                                                    i20 = i17;
                                                    i13 = i18;
                                                    i14 = i19;
                                                    diagnosticAdType5 = diagnosticAdType4;
                                                    str4 = str16;
                                                    r7 = r17;
                                                    aVar8 = aVar6;
                                                    r24 = androidLoad5;
                                                    AdObject adObject13 = adObject3;
                                                    context6 = context5;
                                                    long jB9 = tg.f.b(j12);
                                                    SendDiagnosticEvent sendDiagnosticEvent7 = ((AndroidLoad) r24).sendDiagnosticEvent;
                                                    if (objI instanceof vf.h) {
                                                        str7 = str2;
                                                    } else {
                                                        str7 = str;
                                                    }
                                                    Double d16 = new Double(tg.a.g(jB9, tg.c.MILLISECONDS));
                                                    thB = vf.i.b(objI);
                                                    if (thB != null) {
                                                        errorTokenOrNull = ErrorExtensionsKt.getErrorTokenOrNull(thB);
                                                    } else {
                                                        errorTokenOrNull = null;
                                                    }
                                                    SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent7, str7, d16, (Map) null, (Map) null, adObject13, (Integer) null, errorTokenOrNull, (MediationInfo) null, 172, (Object) null);
                                                    n5.y(objI);
                                                    universalResponse = (UniversalResponseOuterClass.UniversalResponse) objI;
                                                    if (universalResponse.hasError()) {
                                                        ErrorOuterClass.PublicErrorCode errorCode4 = universalResponse.getError().getErrorCode();
                                                        m.e(errorCode4, "getErrorCode(...)");
                                                        errorCode = universalResponse.getError().getErrorCode();
                                                        if (errorCode != null) {
                                                            loadErrorMsg = UnityAdsConstants.Messages.MSG_INTERNAL_ERROR;
                                                        } else {
                                                            loadErrorMsg = UnityAdsConstants.Messages.MSG_INTERNAL_ERROR;
                                                        }
                                                        String str17 = loadErrorMsg;
                                                        String errorText3 = universalResponse.getError().getErrorText();
                                                        ErrorOuterClass.Error error5 = universalResponse.getError();
                                                        m.e(error5, "getError(...)");
                                                        i10 = i13;
                                                        r16 = r7;
                                                        failure = new LoadResult.Failure(errorCode4, str17, null, "gateway", errorText3, ErrorExtensionsKt.getErrorTokenOrNull(error5), 4, null);
                                                        r12 = i14;
                                                    } else {
                                                        adPlayerConfigResponse = universalResponse.getPayload().getAdPlayerConfigResponse();
                                                        AdResponseKt.Dsl.Companion companion3 = AdResponseKt.Dsl.Companion;
                                                        AdResponseOuterClass.AdResponse.Builder builderNewBuilder3 = AdResponseOuterClass.AdResponse.newBuilder();
                                                        m.e(builderNewBuilder3, "newBuilder(...)");
                                                        dsl_create = companion3._create(builderNewBuilder3);
                                                        ByteString adData6 = headerBiddingAdMarkup2.getAdData();
                                                        str8 = str10;
                                                        m.e(adData6, str8);
                                                        dsl_create.setAdData(adData6);
                                                        dsl_create.setAdDataVersion(headerBiddingAdMarkup2.getAdDataVersion());
                                                        ByteString trackingToken3 = adPlayerConfigResponse.getTrackingToken();
                                                        m.e(trackingToken3, "getTrackingToken(...)");
                                                        dsl_create.setTrackingToken(trackingToken3);
                                                        ByteString impressionConfiguration3 = adPlayerConfigResponse.getImpressionConfiguration();
                                                        m.e(impressionConfiguration3, "getImpressionConfiguration(...)");
                                                        dsl_create.setImpressionConfiguration(impressionConfiguration3);
                                                        dsl_create.setImpressionConfigurationVersion(adPlayerConfigResponse.getImpressionConfigurationVersion());
                                                        WebviewConfiguration.WebViewConfiguration webviewConfiguration3 = adPlayerConfigResponse.getWebviewConfiguration();
                                                        m.e(webviewConfiguration3, "getWebviewConfiguration(...)");
                                                        dsl_create.setWebviewConfiguration(webviewConfiguration3);
                                                        ByteString adDataRefreshToken3 = adPlayerConfigResponse.getAdDataRefreshToken();
                                                        m.e(adDataRefreshToken3, "getAdDataRefreshToken(...)");
                                                        dsl_create.setAdDataRefreshToken(adDataRefreshToken3);
                                                        CampaignMetadataOuterClass.CampaignMetadata campaignMetadata3 = adPlayerConfigResponse.getCampaignMetadata();
                                                        m.e(campaignMetadata3, "getCampaignMetadata(...)");
                                                        dsl_create.setCampaignMetadata(campaignMetadata3);
                                                        if (adPlayerConfigResponse.hasError()) {
                                                            ErrorOuterClass.Error error6 = adPlayerConfigResponse.getError();
                                                            m.e(error6, "getError(...)");
                                                            dsl_create.setError(error6);
                                                        }
                                                        adData = adPlayerConfigResponse.getAdData();
                                                        m.e(adData, str8);
                                                        if (ByteStringsKt.isNotEmpty(adData)) {
                                                            ByteString adData7 = adPlayerConfigResponse.getAdData();
                                                            m.e(adData7, str8);
                                                            dsl_create.setAdData(adData7);
                                                            dsl_create.setAdDataVersion(adPlayerConfigResponse.getAdDataVersion());
                                                        }
                                                        adResponse_build = dsl_create._build();
                                                        r11 = r7;
                                                        byteString7 = byteString6;
                                                        diagnosticAdType6 = diagnosticAdType5;
                                                        i21 = i14;
                                                        context7 = context6;
                                                        r14 = r24;
                                                        aVar9 = aVar8;
                                                        r22 = i20;
                                                        i22 = i13;
                                                        UnityAdsLoadOptions unityAdsLoadOptions14 = unityAdsLoadOptions2;
                                                        AdResponseOuterClass.AdResponse adResponse7 = adResponse_build;
                                                        HandleGatewayAdResponse handleGatewayAdResponse7 = ((AndroidLoad) r14).handleGatewayAdResponse;
                                                        m.c(adResponse7);
                                                        if (r22 != 0) {
                                                            z8 = z2;
                                                        } else {
                                                            z8 = false;
                                                        }
                                                        anonymousClass3.L$0 = r14;
                                                        anonymousClass3.L$1 = byteString7;
                                                        anonymousClass3.L$2 = null;
                                                        anonymousClass3.L$3 = null;
                                                        anonymousClass3.L$4 = null;
                                                        anonymousClass3.L$5 = null;
                                                        anonymousClass3.L$6 = null;
                                                        anonymousClass3.L$7 = null;
                                                        anonymousClass3.L$8 = null;
                                                        anonymousClass3.I$0 = i21;
                                                        anonymousClass3.I$1 = i22;
                                                        anonymousClass3.J$0 = r11;
                                                        anonymousClass3.label = 5;
                                                        anonymousClass2 = anonymousClass3;
                                                        objInvoke3 = handleGatewayAdResponse7.invoke(unityAdsLoadOptions14, byteString7, adResponse7, context7, str4, diagnosticAdType6, z8, false, anonymousClass2);
                                                        anonymousClass3 = anonymousClass2;
                                                        if (objInvoke3 == aVar9) {
                                                            return aVar9;
                                                        }
                                                        i13 = i22;
                                                        i14 = i21;
                                                        r30 = r14;
                                                        r10 = r11;
                                                        loadResultHandleGatewayException = (LoadResult) objInvoke3;
                                                        if (loadResultHandleGatewayException instanceof LoadResult.Success) {
                                                            ad2 = ((AndroidLoad) r30).adRepository.getAd(byteString7);
                                                            if (ad2 == null) {
                                                                loadResultHandleGatewayException = new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED, LoadResult.MSG_AD_OBJECT, null, "ad_object_not_found", null, null, 52, null);
                                                            } else {
                                                                loadResultHandleGatewayException = new LoadResult.Success(ad2);
                                                            }
                                                        } else if (!(loadResultHandleGatewayException instanceof LoadResult.Failure)) {
                                                            throw new bb.m(false);
                                                        }
                                                        r19 = r10;
                                                        failure2 = loadResultHandleGatewayException;
                                                        i10 = i13;
                                                        r20 = i14;
                                                        r110 = r19;
                                                    }
                                                    if (r12 == 0) {
                                                        anonymousClass3.this$0.sessionRepository.setLastLoadLatency((int) com.google.android.recaptcha.internal.a.b(r16));
                                                        if (failure instanceof LoadResult.Success) {
                                                            anonymousClass3.this$0.sessionRepository.incrementSuccessCount();
                                                        } else {
                                                            if (failure instanceof LoadResult.Failure) {
                                                                throw new bb.m(false);
                                                            }
                                                            anonymousClass3.this$0.sessionRepository.incrementAllErrorsCount();
                                                            if (anonymousClass3.this$0.isCachePhaseFailure((LoadResult.Failure) failure)) {
                                                                anonymousClass3.this$0.sessionRepository.incrementCacheTimeoutErrorsCount();
                                                            }
                                                        }
                                                    }
                                                    return failure;
                                                } catch (Throwable th10) {
                                                    th = th10;
                                                    i14 = i15;
                                                    r30 = androidLoad3;
                                                    i13 = i10;
                                                    j12 = jB;
                                                    headerBiddingAdMarkup2 = headerBiddingAdMarkup3;
                                                    byteString5 = byteString8;
                                                    unityAdsLoadOptions2 = unityAdsLoadOptions4;
                                                    diagnosticAdType4 = diagnosticAdType7;
                                                    aVar7 = aVar4;
                                                    r27 = r28;
                                                    objI = n5.i(th);
                                                    r24 = r30;
                                                    diagnosticAdType5 = diagnosticAdType4;
                                                    str4 = str6;
                                                    i20 = i16;
                                                    byteString6 = byteString5;
                                                    r7 = r27;
                                                    aVar8 = aVar7;
                                                }
                                            } catch (Throwable th11) {
                                                th = th11;
                                                r28 = r27;
                                                unityAdsLoadOptions4 = unityAdsLoadOptions3;
                                                str6 = str5;
                                                byteString8 = byteString4;
                                                headerBiddingAdMarkup3 = headerBiddingAdMarkup;
                                                i14 = i15;
                                                r30 = androidLoad3;
                                                i13 = i10;
                                                j12 = jB;
                                                headerBiddingAdMarkup2 = headerBiddingAdMarkup3;
                                                byteString5 = byteString8;
                                                unityAdsLoadOptions2 = unityAdsLoadOptions4;
                                                diagnosticAdType4 = diagnosticAdType7;
                                                aVar7 = aVar4;
                                                r27 = r28;
                                                objI = n5.i(th);
                                                r24 = r30;
                                                diagnosticAdType5 = diagnosticAdType4;
                                                str4 = str6;
                                                i20 = i16;
                                                byteString6 = byteString5;
                                                r7 = r27;
                                                aVar8 = aVar7;
                                                AdObject adObject14 = adObject3;
                                                context6 = context5;
                                                long jB10 = tg.f.b(j12);
                                                SendDiagnosticEvent sendDiagnosticEvent8 = ((AndroidLoad) r24).sendDiagnosticEvent;
                                                if (objI instanceof vf.h) {
                                                    str7 = str2;
                                                } else {
                                                    str7 = str;
                                                }
                                                Double d17 = new Double(tg.a.g(jB10, tg.c.MILLISECONDS));
                                                thB = vf.i.b(objI);
                                                if (thB != null) {
                                                    errorTokenOrNull = ErrorExtensionsKt.getErrorTokenOrNull(thB);
                                                } else {
                                                    errorTokenOrNull = null;
                                                }
                                                SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent8, str7, d17, (Map) null, (Map) null, adObject14, (Integer) null, errorTokenOrNull, (MediationInfo) null, 172, (Object) null);
                                                n5.y(objI);
                                                universalResponse = (UniversalResponseOuterClass.UniversalResponse) objI;
                                                if (universalResponse.hasError()) {
                                                    ErrorOuterClass.PublicErrorCode errorCode5 = universalResponse.getError().getErrorCode();
                                                    m.e(errorCode5, "getErrorCode(...)");
                                                    errorCode = universalResponse.getError().getErrorCode();
                                                    if (errorCode != null) {
                                                        loadErrorMsg = UnityAdsConstants.Messages.MSG_INTERNAL_ERROR;
                                                    } else {
                                                        loadErrorMsg = UnityAdsConstants.Messages.MSG_INTERNAL_ERROR;
                                                    }
                                                    String str18 = loadErrorMsg;
                                                    String errorText4 = universalResponse.getError().getErrorText();
                                                    ErrorOuterClass.Error error7 = universalResponse.getError();
                                                    m.e(error7, "getError(...)");
                                                    i10 = i13;
                                                    r16 = r7;
                                                    failure = new LoadResult.Failure(errorCode5, str18, null, "gateway", errorText4, ErrorExtensionsKt.getErrorTokenOrNull(error7), 4, null);
                                                    r12 = i14;
                                                } else {
                                                    adPlayerConfigResponse = universalResponse.getPayload().getAdPlayerConfigResponse();
                                                    AdResponseKt.Dsl.Companion companion4 = AdResponseKt.Dsl.Companion;
                                                    AdResponseOuterClass.AdResponse.Builder builderNewBuilder4 = AdResponseOuterClass.AdResponse.newBuilder();
                                                    m.e(builderNewBuilder4, "newBuilder(...)");
                                                    dsl_create = companion4._create(builderNewBuilder4);
                                                    ByteString adData8 = headerBiddingAdMarkup2.getAdData();
                                                    str8 = str10;
                                                    m.e(adData8, str8);
                                                    dsl_create.setAdData(adData8);
                                                    dsl_create.setAdDataVersion(headerBiddingAdMarkup2.getAdDataVersion());
                                                    ByteString trackingToken4 = adPlayerConfigResponse.getTrackingToken();
                                                    m.e(trackingToken4, "getTrackingToken(...)");
                                                    dsl_create.setTrackingToken(trackingToken4);
                                                    ByteString impressionConfiguration4 = adPlayerConfigResponse.getImpressionConfiguration();
                                                    m.e(impressionConfiguration4, "getImpressionConfiguration(...)");
                                                    dsl_create.setImpressionConfiguration(impressionConfiguration4);
                                                    dsl_create.setImpressionConfigurationVersion(adPlayerConfigResponse.getImpressionConfigurationVersion());
                                                    WebviewConfiguration.WebViewConfiguration webviewConfiguration4 = adPlayerConfigResponse.getWebviewConfiguration();
                                                    m.e(webviewConfiguration4, "getWebviewConfiguration(...)");
                                                    dsl_create.setWebviewConfiguration(webviewConfiguration4);
                                                    ByteString adDataRefreshToken4 = adPlayerConfigResponse.getAdDataRefreshToken();
                                                    m.e(adDataRefreshToken4, "getAdDataRefreshToken(...)");
                                                    dsl_create.setAdDataRefreshToken(adDataRefreshToken4);
                                                    CampaignMetadataOuterClass.CampaignMetadata campaignMetadata4 = adPlayerConfigResponse.getCampaignMetadata();
                                                    m.e(campaignMetadata4, "getCampaignMetadata(...)");
                                                    dsl_create.setCampaignMetadata(campaignMetadata4);
                                                    if (adPlayerConfigResponse.hasError()) {
                                                        ErrorOuterClass.Error error8 = adPlayerConfigResponse.getError();
                                                        m.e(error8, "getError(...)");
                                                        dsl_create.setError(error8);
                                                    }
                                                    adData = adPlayerConfigResponse.getAdData();
                                                    m.e(adData, str8);
                                                    if (ByteStringsKt.isNotEmpty(adData)) {
                                                        ByteString adData9 = adPlayerConfigResponse.getAdData();
                                                        m.e(adData9, str8);
                                                        dsl_create.setAdData(adData9);
                                                        dsl_create.setAdDataVersion(adPlayerConfigResponse.getAdDataVersion());
                                                    }
                                                    adResponse_build = dsl_create._build();
                                                    r11 = r7;
                                                    byteString7 = byteString6;
                                                    diagnosticAdType6 = diagnosticAdType5;
                                                    i21 = i14;
                                                    context7 = context6;
                                                    r14 = r24;
                                                    aVar9 = aVar8;
                                                    r22 = i20;
                                                    i22 = i13;
                                                    UnityAdsLoadOptions unityAdsLoadOptions15 = unityAdsLoadOptions2;
                                                    AdResponseOuterClass.AdResponse adResponse8 = adResponse_build;
                                                    HandleGatewayAdResponse handleGatewayAdResponse8 = ((AndroidLoad) r14).handleGatewayAdResponse;
                                                    m.c(adResponse8);
                                                    if (r22 != 0) {
                                                        z8 = z2;
                                                    } else {
                                                        z8 = false;
                                                    }
                                                    anonymousClass3.L$0 = r14;
                                                    anonymousClass3.L$1 = byteString7;
                                                    anonymousClass3.L$2 = null;
                                                    anonymousClass3.L$3 = null;
                                                    anonymousClass3.L$4 = null;
                                                    anonymousClass3.L$5 = null;
                                                    anonymousClass3.L$6 = null;
                                                    anonymousClass3.L$7 = null;
                                                    anonymousClass3.L$8 = null;
                                                    anonymousClass3.I$0 = i21;
                                                    anonymousClass3.I$1 = i22;
                                                    anonymousClass3.J$0 = r11;
                                                    anonymousClass3.label = 5;
                                                    anonymousClass2 = anonymousClass3;
                                                    objInvoke3 = handleGatewayAdResponse8.invoke(unityAdsLoadOptions15, byteString7, adResponse8, context7, str4, diagnosticAdType6, z8, false, anonymousClass2);
                                                    anonymousClass3 = anonymousClass2;
                                                    if (objInvoke3 == aVar9) {
                                                        return aVar9;
                                                    }
                                                    i13 = i22;
                                                    i14 = i21;
                                                    r30 = r14;
                                                    r10 = r11;
                                                    loadResultHandleGatewayException = (LoadResult) objInvoke3;
                                                    if (loadResultHandleGatewayException instanceof LoadResult.Success) {
                                                        ad2 = ((AndroidLoad) r30).adRepository.getAd(byteString7);
                                                        if (ad2 == null) {
                                                            loadResultHandleGatewayException = new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED, LoadResult.MSG_AD_OBJECT, null, "ad_object_not_found", null, null, 52, null);
                                                        } else {
                                                            loadResultHandleGatewayException = new LoadResult.Success(ad2);
                                                        }
                                                    } else if (!(loadResultHandleGatewayException instanceof LoadResult.Failure)) {
                                                        throw new bb.m(false);
                                                    }
                                                    r19 = r10;
                                                    failure2 = loadResultHandleGatewayException;
                                                    i10 = i13;
                                                    r20 = i14;
                                                    r110 = r19;
                                                    failure = failure2;
                                                    r12 = r20;
                                                    r16 = r110;
                                                }
                                                if (r12 == 0) {
                                                    anonymousClass3.this$0.sessionRepository.setLastLoadLatency((int) com.google.android.recaptcha.internal.a.b(r16));
                                                    if (failure instanceof LoadResult.Success) {
                                                        anonymousClass3.this$0.sessionRepository.incrementSuccessCount();
                                                    } else {
                                                        if (failure instanceof LoadResult.Failure) {
                                                            throw new bb.m(false);
                                                        }
                                                        anonymousClass3.this$0.sessionRepository.incrementAllErrorsCount();
                                                        if (anonymousClass3.this$0.isCachePhaseFailure((LoadResult.Failure) failure)) {
                                                            anonymousClass3.this$0.sessionRepository.incrementCacheTimeoutErrorsCount();
                                                        }
                                                    }
                                                }
                                                return failure;
                                            }
                                        } catch (Throwable th12) {
                                            th = th12;
                                            context5 = context4;
                                            r28 = r27;
                                            unityAdsLoadOptions4 = unityAdsLoadOptions3;
                                            str6 = str5;
                                            byteString8 = byteString4;
                                            headerBiddingAdMarkup3 = headerBiddingAdMarkup;
                                            i14 = i15;
                                            r30 = androidLoad3;
                                            i13 = i10;
                                            j12 = jB;
                                            headerBiddingAdMarkup2 = headerBiddingAdMarkup3;
                                            byteString5 = byteString8;
                                            unityAdsLoadOptions2 = unityAdsLoadOptions4;
                                            diagnosticAdType4 = diagnosticAdType7;
                                            aVar7 = aVar4;
                                            r27 = r28;
                                            objI = n5.i(th);
                                            r24 = r30;
                                            diagnosticAdType5 = diagnosticAdType4;
                                            str4 = str6;
                                            i20 = i16;
                                            byteString6 = byteString5;
                                            r7 = r27;
                                            aVar8 = aVar7;
                                            AdObject adObject15 = adObject3;
                                            context6 = context5;
                                            long jB11 = tg.f.b(j12);
                                            SendDiagnosticEvent sendDiagnosticEvent9 = ((AndroidLoad) r24).sendDiagnosticEvent;
                                            if (objI instanceof vf.h) {
                                                str7 = str2;
                                            } else {
                                                str7 = str;
                                            }
                                            Double d18 = new Double(tg.a.g(jB11, tg.c.MILLISECONDS));
                                            thB = vf.i.b(objI);
                                            if (thB != null) {
                                                errorTokenOrNull = ErrorExtensionsKt.getErrorTokenOrNull(thB);
                                            } else {
                                                errorTokenOrNull = null;
                                            }
                                            SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent9, str7, d18, (Map) null, (Map) null, adObject15, (Integer) null, errorTokenOrNull, (MediationInfo) null, 172, (Object) null);
                                            n5.y(objI);
                                            universalResponse = (UniversalResponseOuterClass.UniversalResponse) objI;
                                            if (universalResponse.hasError()) {
                                                ErrorOuterClass.PublicErrorCode errorCode6 = universalResponse.getError().getErrorCode();
                                                m.e(errorCode6, "getErrorCode(...)");
                                                errorCode = universalResponse.getError().getErrorCode();
                                                if (errorCode != null) {
                                                    loadErrorMsg = UnityAdsConstants.Messages.MSG_INTERNAL_ERROR;
                                                } else {
                                                    loadErrorMsg = UnityAdsConstants.Messages.MSG_INTERNAL_ERROR;
                                                }
                                                String str19 = loadErrorMsg;
                                                String errorText5 = universalResponse.getError().getErrorText();
                                                ErrorOuterClass.Error error9 = universalResponse.getError();
                                                m.e(error9, "getError(...)");
                                                i10 = i13;
                                                r16 = r7;
                                                failure = new LoadResult.Failure(errorCode6, str19, null, "gateway", errorText5, ErrorExtensionsKt.getErrorTokenOrNull(error9), 4, null);
                                                r12 = i14;
                                            } else {
                                                adPlayerConfigResponse = universalResponse.getPayload().getAdPlayerConfigResponse();
                                                AdResponseKt.Dsl.Companion companion5 = AdResponseKt.Dsl.Companion;
                                                AdResponseOuterClass.AdResponse.Builder builderNewBuilder5 = AdResponseOuterClass.AdResponse.newBuilder();
                                                m.e(builderNewBuilder5, "newBuilder(...)");
                                                dsl_create = companion5._create(builderNewBuilder5);
                                                ByteString adData10 = headerBiddingAdMarkup2.getAdData();
                                                str8 = str10;
                                                m.e(adData10, str8);
                                                dsl_create.setAdData(adData10);
                                                dsl_create.setAdDataVersion(headerBiddingAdMarkup2.getAdDataVersion());
                                                ByteString trackingToken5 = adPlayerConfigResponse.getTrackingToken();
                                                m.e(trackingToken5, "getTrackingToken(...)");
                                                dsl_create.setTrackingToken(trackingToken5);
                                                ByteString impressionConfiguration5 = adPlayerConfigResponse.getImpressionConfiguration();
                                                m.e(impressionConfiguration5, "getImpressionConfiguration(...)");
                                                dsl_create.setImpressionConfiguration(impressionConfiguration5);
                                                dsl_create.setImpressionConfigurationVersion(adPlayerConfigResponse.getImpressionConfigurationVersion());
                                                WebviewConfiguration.WebViewConfiguration webviewConfiguration5 = adPlayerConfigResponse.getWebviewConfiguration();
                                                m.e(webviewConfiguration5, "getWebviewConfiguration(...)");
                                                dsl_create.setWebviewConfiguration(webviewConfiguration5);
                                                ByteString adDataRefreshToken5 = adPlayerConfigResponse.getAdDataRefreshToken();
                                                m.e(adDataRefreshToken5, "getAdDataRefreshToken(...)");
                                                dsl_create.setAdDataRefreshToken(adDataRefreshToken5);
                                                CampaignMetadataOuterClass.CampaignMetadata campaignMetadata5 = adPlayerConfigResponse.getCampaignMetadata();
                                                m.e(campaignMetadata5, "getCampaignMetadata(...)");
                                                dsl_create.setCampaignMetadata(campaignMetadata5);
                                                if (adPlayerConfigResponse.hasError()) {
                                                    ErrorOuterClass.Error error10 = adPlayerConfigResponse.getError();
                                                    m.e(error10, "getError(...)");
                                                    dsl_create.setError(error10);
                                                }
                                                adData = adPlayerConfigResponse.getAdData();
                                                m.e(adData, str8);
                                                if (ByteStringsKt.isNotEmpty(adData)) {
                                                    ByteString adData11 = adPlayerConfigResponse.getAdData();
                                                    m.e(adData11, str8);
                                                    dsl_create.setAdData(adData11);
                                                    dsl_create.setAdDataVersion(adPlayerConfigResponse.getAdDataVersion());
                                                }
                                                adResponse_build = dsl_create._build();
                                                r11 = r7;
                                                byteString7 = byteString6;
                                                diagnosticAdType6 = diagnosticAdType5;
                                                i21 = i14;
                                                context7 = context6;
                                                r14 = r24;
                                                aVar9 = aVar8;
                                                r22 = i20;
                                                i22 = i13;
                                                UnityAdsLoadOptions unityAdsLoadOptions16 = unityAdsLoadOptions2;
                                                AdResponseOuterClass.AdResponse adResponse9 = adResponse_build;
                                                HandleGatewayAdResponse handleGatewayAdResponse9 = ((AndroidLoad) r14).handleGatewayAdResponse;
                                                m.c(adResponse9);
                                                if (r22 != 0) {
                                                    z8 = z2;
                                                } else {
                                                    z8 = false;
                                                }
                                                anonymousClass3.L$0 = r14;
                                                anonymousClass3.L$1 = byteString7;
                                                anonymousClass3.L$2 = null;
                                                anonymousClass3.L$3 = null;
                                                anonymousClass3.L$4 = null;
                                                anonymousClass3.L$5 = null;
                                                anonymousClass3.L$6 = null;
                                                anonymousClass3.L$7 = null;
                                                anonymousClass3.L$8 = null;
                                                anonymousClass3.I$0 = i21;
                                                anonymousClass3.I$1 = i22;
                                                anonymousClass3.J$0 = r11;
                                                anonymousClass3.label = 5;
                                                anonymousClass2 = anonymousClass3;
                                                objInvoke3 = handleGatewayAdResponse9.invoke(unityAdsLoadOptions16, byteString7, adResponse9, context7, str4, diagnosticAdType6, z8, false, anonymousClass2);
                                                anonymousClass3 = anonymousClass2;
                                                if (objInvoke3 == aVar9) {
                                                    return aVar9;
                                                }
                                                i13 = i22;
                                                i14 = i21;
                                                r30 = r14;
                                                r10 = r11;
                                                loadResultHandleGatewayException = (LoadResult) objInvoke3;
                                                if (loadResultHandleGatewayException instanceof LoadResult.Success) {
                                                    ad2 = ((AndroidLoad) r30).adRepository.getAd(byteString7);
                                                    if (ad2 == null) {
                                                        loadResultHandleGatewayException = new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED, LoadResult.MSG_AD_OBJECT, null, "ad_object_not_found", null, null, 52, null);
                                                    } else {
                                                        loadResultHandleGatewayException = new LoadResult.Success(ad2);
                                                    }
                                                } else if (!(loadResultHandleGatewayException instanceof LoadResult.Failure)) {
                                                    throw new bb.m(false);
                                                }
                                                r19 = r10;
                                                failure2 = loadResultHandleGatewayException;
                                                i10 = i13;
                                                r20 = i14;
                                                r110 = r19;
                                                failure = failure2;
                                                r12 = r20;
                                                r16 = r110;
                                            }
                                            if (r12 == 0) {
                                                anonymousClass3.this$0.sessionRepository.setLastLoadLatency((int) com.google.android.recaptcha.internal.a.b(r16));
                                                if (failure instanceof LoadResult.Success) {
                                                    anonymousClass3.this$0.sessionRepository.incrementSuccessCount();
                                                } else {
                                                    if (failure instanceof LoadResult.Failure) {
                                                        throw new bb.m(false);
                                                    }
                                                    anonymousClass3.this$0.sessionRepository.incrementAllErrorsCount();
                                                    if (anonymousClass3.this$0.isCachePhaseFailure((LoadResult.Failure) failure)) {
                                                        anonymousClass3.this$0.sessionRepository.incrementCacheTimeoutErrorsCount();
                                                    }
                                                }
                                            }
                                            return failure;
                                        }
                                    } catch (Throwable th13) {
                                        th = th13;
                                        diagnosticAdType7 = diagnosticAdType3;
                                    }
                                } catch (UnityAdsNetworkException e18) {
                                    e = e18;
                                    i14 = i15;
                                    r30 = androidLoad3;
                                    i13 = i10;
                                    r29 = r27;
                                    loadResultHandleGatewayException = r30.handleGatewayException(e);
                                    r19 = r29;
                                    failure2 = loadResultHandleGatewayException;
                                    i10 = i13;
                                    r20 = i14;
                                    r110 = r19;
                                    failure = failure2;
                                    r12 = r20;
                                    r16 = r110;
                                    if (r12 == 0) {
                                        anonymousClass3.this$0.sessionRepository.setLastLoadLatency((int) com.google.android.recaptcha.internal.a.b(r16));
                                        if (failure instanceof LoadResult.Success) {
                                            anonymousClass3.this$0.sessionRepository.incrementSuccessCount();
                                        } else {
                                            if (failure instanceof LoadResult.Failure) {
                                                throw new bb.m(false);
                                            }
                                            anonymousClass3.this$0.sessionRepository.incrementAllErrorsCount();
                                            if (anonymousClass3.this$0.isCachePhaseFailure((LoadResult.Failure) failure)) {
                                                anonymousClass3.this$0.sessionRepository.incrementCacheTimeoutErrorsCount();
                                            }
                                        }
                                    }
                                    return failure;
                                }
                            } catch (UnityAdsNetworkException e19) {
                                e = e19;
                                r27 = r13;
                            }
                        } catch (UnityAdsNetworkException e20) {
                            e = e20;
                            r30 = androidLoad11;
                            loadResultHandleGatewayException = r30.handleGatewayException(e);
                            r19 = r29;
                            failure2 = loadResultHandleGatewayException;
                            i10 = i13;
                            r20 = i14;
                            r110 = r19;
                            failure = failure2;
                            r12 = r20;
                            r16 = r110;
                            if (r12 == 0) {
                                anonymousClass3.this$0.sessionRepository.setLastLoadLatency((int) com.google.android.recaptcha.internal.a.b(r16));
                                if (failure instanceof LoadResult.Success) {
                                    anonymousClass3.this$0.sessionRepository.incrementSuccessCount();
                                } else {
                                    if (failure instanceof LoadResult.Failure) {
                                        throw new bb.m(false);
                                    }
                                    anonymousClass3.this$0.sessionRepository.incrementAllErrorsCount();
                                    if (anonymousClass3.this$0.isCachePhaseFailure((LoadResult.Failure) failure)) {
                                        anonymousClass3.this$0.sessionRepository.incrementCacheTimeoutErrorsCount();
                                    }
                                }
                            }
                            return failure;
                        }
                    }
                } catch (UnityAdsNetworkException e21) {
                    e = e21;
                }
            } else {
                n5.y(obj);
                c0 c0Var = (c0) anonymousClass3.L$0;
                boolean z10 = anonymousClass3.$bannerSize != null;
                LoadConfigurationInternal loadConfigurationInternal = anonymousClass3.$loadOptions.loadConfiguration;
                i10 = (loadConfigurationInternal != null ? loadConfigurationInternal.getAdType() : null) == LoadAdType.REWARDED_OFFERS ? 1 : 0;
                long jB12 = tg.d.b();
                AndroidLoad androidLoad12 = anonymousClass3.this$0;
                HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup6 = anonymousClass3.$headerBiddingAdMarkup;
                ByteString byteString13 = anonymousClass3.$opportunityId;
                String str20 = anonymousClass3.$placement;
                UnityAdsLoadOptions unityAdsLoadOptions17 = anonymousClass3.$loadOptions;
                AdRequestOuterClass.BannerSize bannerSize = anonymousClass3.$bannerSize;
                str = "native_load_config_failure_time";
                Context context12 = anonymousClass3.$context;
                try {
                    try {
                        if (androidLoad12.sessionRepository.isSdkInitialized()) {
                            DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType14 = z10 ? DiagnosticEventRequestOuterClass.DiagnosticAdType.DIAGNOSTIC_AD_TYPE_BANNER : DiagnosticEventRequestOuterClass.DiagnosticAdType.DIAGNOSTIC_AD_TYPE_FULLSCREEN;
                            boolean zIsEmpty = headerBiddingAdMarkup6.getAdData().isEmpty();
                            boolean z11 = !zIsEmpty;
                            try {
                                AdObject tmpAdObject = androidLoad12.getTmpAdObject(byteString13, str20, z11, diagnosticAdType14, unityAdsLoadOptions17);
                                str2 = "native_load_config_success_time";
                                try {
                                    LoadConfigurationInternal loadConfigurationInternal2 = unityAdsLoadOptions17.loadConfiguration;
                                    if (loadConfigurationInternal2 != null) {
                                        try {
                                            ValidateExtrasSize validateExtrasSize = androidLoad12.validateExtrasSize;
                                            Map<String, String> extras = loadConfigurationInternal2.getExtras();
                                            validateExtrasSize.invoke(extras, "load", tmpAdObject);
                                            obj3 = extras;
                                        } catch (UnityAdsNetworkException e22) {
                                            e = e22;
                                            androidLoad12 = androidLoad12;
                                            i14 = z10 ? 1 : 0;
                                            r30 = androidLoad12;
                                            j11 = jB12;
                                            i13 = i10;
                                            r29 = j11;
                                            loadResultHandleGatewayException = r30.handleGatewayException(e);
                                            r19 = r29;
                                            failure2 = loadResultHandleGatewayException;
                                            i10 = i13;
                                            r20 = i14;
                                            r110 = r19;
                                            failure = failure2;
                                            r12 = r20;
                                            r16 = r110;
                                            if (r12 == 0) {
                                                anonymousClass3.this$0.sessionRepository.setLastLoadLatency((int) com.google.android.recaptcha.internal.a.b(r16));
                                                if (failure instanceof LoadResult.Success) {
                                                    anonymousClass3.this$0.sessionRepository.incrementSuccessCount();
                                                } else {
                                                    if (failure instanceof LoadResult.Failure) {
                                                        throw new bb.m(false);
                                                    }
                                                    anonymousClass3.this$0.sessionRepository.incrementAllErrorsCount();
                                                    if (anonymousClass3.this$0.isCachePhaseFailure((LoadResult.Failure) failure)) {
                                                        anonymousClass3.this$0.sessionRepository.incrementCacheTimeoutErrorsCount();
                                                    }
                                                }
                                            }
                                            return failure;
                                        }
                                    } else {
                                        obj3 = aVar13;
                                    }
                                    try {
                                        if (zIsEmpty) {
                                            if (i10 == 0) {
                                                androidLoad12.incrementLoadRequestCount(z10);
                                            }
                                            try {
                                                GetAdRequest getAdRequest = androidLoad12.getAdRequest;
                                                LoadConfigurationInternal loadConfigurationInternal3 = unityAdsLoadOptions17.loadConfiguration;
                                                anonymousClass3.L$0 = androidLoad12;
                                                anonymousClass3.L$1 = byteString13;
                                                anonymousClass3.L$2 = str20;
                                                anonymousClass3.L$3 = unityAdsLoadOptions17;
                                                anonymousClass3.L$4 = context12;
                                                anonymousClass3.L$5 = c0Var;
                                                anonymousClass3.L$6 = diagnosticAdType14;
                                                anonymousClass3.L$7 = tmpAdObject;
                                                anonymousClass3.I$0 = z10 ? 1 : 0;
                                                anonymousClass3.I$1 = i10;
                                                anonymousClass3.J$0 = jB12;
                                                boolean z12 = z11;
                                                anonymousClass3.I$2 = z12 ? 1 : 0;
                                                anonymousClass3.label = 1;
                                                androidLoad = androidLoad12;
                                                objInvoke = getAdRequest.invoke(str20, byteString13, bannerSize, loadConfigurationInternal3, anonymousClass3);
                                                bg.a aVar14 = aVar13;
                                                if (objInvoke == aVar14) {
                                                    return aVar14;
                                                }
                                                boolean z13 = z10 ? 1 : 0;
                                                byteString = byteString13;
                                                unityAdsLoadOptions = unityAdsLoadOptions17;
                                                diagnosticAdType = diagnosticAdType14;
                                                i4 = z13 ? 1 : 0;
                                                str3 = str20;
                                                context = context12;
                                                adObject = tmpAdObject;
                                                aVar = aVar14;
                                                j = jB12;
                                                r15 = z12;
                                                UniversalRequestOuterClass.UniversalRequest universalRequest3 = (UniversalRequestOuterClass.UniversalRequest) objInvoke;
                                                RequestPolicy requestPolicyInvoke3 = androidLoad.getRequestPolicy.invoke();
                                                byteString3 = byteString;
                                                jB2 = tg.d.b();
                                                GatewayClient gatewayClient3 = androidLoad.gatewayClient;
                                                OperationType operationType3 = OperationType.LOAD;
                                                anonymousClass3.L$0 = androidLoad;
                                                aVar12 = aVar;
                                                anonymousClass3.L$1 = byteString3;
                                                anonymousClass3.L$2 = str3;
                                                anonymousClass3.L$3 = unityAdsLoadOptions;
                                                anonymousClass3.L$4 = context;
                                                anonymousClass3.L$5 = diagnosticAdType;
                                                anonymousClass3.L$6 = adObject;
                                                context8 = context;
                                                anonymousClass3.L$7 = null;
                                                anonymousClass3.I$0 = i4;
                                                anonymousClass3.I$1 = i10;
                                                anonymousClass3.J$0 = j;
                                                anonymousClass3.I$2 = r15;
                                                anonymousClass3.J$1 = jB2;
                                                anonymousClass3.label = 2;
                                                j16 = jB2;
                                                unityAdsLoadOptions2 = unityAdsLoadOptions;
                                                r25 = r15;
                                                aVar11 = aVar12;
                                                context3 = context8;
                                                byteString3 = byteString3;
                                                str4 = str3;
                                                z2 = true;
                                                objRequest$default = GatewayClient.DefaultImpls.request$default(gatewayClient3, null, universalRequest3, requestPolicyInvoke3, operationType3, anonymousClass3, 1, null);
                                                if (objRequest$default == aVar11) {
                                                    return aVar11;
                                                }
                                                i12 = i10;
                                                j15 = j;
                                                i11 = r25 == true ? 1 : 0;
                                                byteString2 = byteString3;
                                                context2 = context3;
                                                j10 = j16;
                                                adObject2 = adObject;
                                                diagnosticAdType2 = diagnosticAdType;
                                                androidLoad2 = androidLoad;
                                                aVar3 = aVar11;
                                                objI2 = (UniversalResponseOuterClass.UniversalResponse) objRequest$default;
                                                byteString3 = byteString2;
                                                r23 = i11;
                                                i13 = i12;
                                                i14 = i4;
                                                j14 = j15;
                                                r18 = androidLoad2;
                                                aVar10 = aVar3;
                                                AdObject adObject16 = adObject2;
                                                long jB13 = tg.f.b(j10);
                                                SendDiagnosticEvent sendDiagnosticEvent10 = ((AndroidLoad) r18).sendDiagnosticEvent;
                                                if (objI2 instanceof vf.h) {
                                                    str9 = str2;
                                                } else {
                                                    str9 = str;
                                                }
                                                Double d19 = new Double(tg.a.g(jB13, tg.c.MILLISECONDS));
                                                thB2 = vf.i.b(objI2);
                                                if (thB2 != null) {
                                                    errorTokenOrNull2 = ErrorExtensionsKt.getErrorTokenOrNull(thB2);
                                                } else {
                                                    errorTokenOrNull2 = null;
                                                }
                                                SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent10, str9, d19, (Map) null, (Map) null, adObject16, (Integer) null, errorTokenOrNull2, (MediationInfo) null, 172, (Object) null);
                                                n5.y(objI2);
                                                adResponse_build = ((UniversalResponseOuterClass.UniversalResponse) objI2).getPayload().getAdResponse();
                                                DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType15 = diagnosticAdType2;
                                                i21 = i14;
                                                context7 = context2;
                                                r14 = r18;
                                                r11 = j14;
                                                diagnosticAdType6 = diagnosticAdType15;
                                                byteString7 = byteString3;
                                                aVar9 = aVar10;
                                                r22 = r23;
                                                i22 = i13;
                                                UnityAdsLoadOptions unityAdsLoadOptions18 = unityAdsLoadOptions2;
                                                AdResponseOuterClass.AdResponse adResponse10 = adResponse_build;
                                                HandleGatewayAdResponse handleGatewayAdResponse10 = ((AndroidLoad) r14).handleGatewayAdResponse;
                                                m.c(adResponse10);
                                                if (r22 != 0) {
                                                    z8 = z2;
                                                } else {
                                                    z8 = false;
                                                }
                                                anonymousClass3.L$0 = r14;
                                                anonymousClass3.L$1 = byteString7;
                                                anonymousClass3.L$2 = null;
                                                anonymousClass3.L$3 = null;
                                                anonymousClass3.L$4 = null;
                                                anonymousClass3.L$5 = null;
                                                anonymousClass3.L$6 = null;
                                                anonymousClass3.L$7 = null;
                                                anonymousClass3.L$8 = null;
                                                anonymousClass3.I$0 = i21;
                                                anonymousClass3.I$1 = i22;
                                                anonymousClass3.J$0 = r11;
                                                anonymousClass3.label = 5;
                                                anonymousClass2 = anonymousClass3;
                                                objInvoke3 = handleGatewayAdResponse10.invoke(unityAdsLoadOptions18, byteString7, adResponse10, context7, str4, diagnosticAdType6, z8, false, anonymousClass2);
                                                anonymousClass3 = anonymousClass2;
                                                if (objInvoke3 == aVar9) {
                                                    return aVar9;
                                                }
                                                i13 = i22;
                                                i14 = i21;
                                                r30 = r14;
                                                r10 = r11;
                                                loadResultHandleGatewayException = (LoadResult) objInvoke3;
                                                if (loadResultHandleGatewayException instanceof LoadResult.Success) {
                                                    ad2 = ((AndroidLoad) r30).adRepository.getAd(byteString7);
                                                    if (ad2 == null) {
                                                        loadResultHandleGatewayException = new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED, LoadResult.MSG_AD_OBJECT, null, "ad_object_not_found", null, null, 52, null);
                                                    } else {
                                                        loadResultHandleGatewayException = new LoadResult.Success(ad2);
                                                    }
                                                } else if (!(loadResultHandleGatewayException instanceof LoadResult.Failure)) {
                                                    throw new bb.m(false);
                                                }
                                                r19 = r10;
                                                failure2 = loadResultHandleGatewayException;
                                                i10 = i13;
                                                r20 = i14;
                                                r110 = r19;
                                            } catch (UnityAdsNetworkException e23) {
                                                e = e23;
                                                obj3 = androidLoad12;
                                                i14 = z10 ? 1 : 0;
                                                obj2 = obj3;
                                                j13 = jB12;
                                                r30 = obj2;
                                                j11 = j13;
                                                i13 = i10;
                                                r29 = j11;
                                                loadResultHandleGatewayException = r30.handleGatewayException(e);
                                                r19 = r29;
                                                failure2 = loadResultHandleGatewayException;
                                                i10 = i13;
                                                r20 = i14;
                                                r110 = r19;
                                                failure = failure2;
                                                r12 = r20;
                                                r16 = r110;
                                                if (r12 == 0) {
                                                    anonymousClass3.this$0.sessionRepository.setLastLoadLatency((int) com.google.android.recaptcha.internal.a.b(r16));
                                                    if (failure instanceof LoadResult.Success) {
                                                        anonymousClass3.this$0.sessionRepository.incrementSuccessCount();
                                                    } else {
                                                        if (failure instanceof LoadResult.Failure) {
                                                            throw new bb.m(false);
                                                        }
                                                        anonymousClass3.this$0.sessionRepository.incrementAllErrorsCount();
                                                        if (anonymousClass3.this$0.isCachePhaseFailure((LoadResult.Failure) failure)) {
                                                            anonymousClass3.this$0.sessionRepository.incrementCacheTimeoutErrorsCount();
                                                        }
                                                    }
                                                }
                                                return failure;
                                            }
                                        } else {
                                            bg.a aVar15 = aVar13;
                                            z2 = true;
                                            try {
                                                androidLoad12.incrementLoadRequestAdmCount(z10);
                                                GetAdPlayerConfigRequest getAdPlayerConfigRequest = androidLoad12.getAdPlayerConfigRequest;
                                                ByteString configurationToken = headerBiddingAdMarkup6.getConfigurationToken();
                                                m.e(configurationToken, "getConfigurationToken(...)");
                                                AdFormatOuterClass.AdFormat adFormat = bannerSize != null ? AdFormatOuterClass.AdFormat.AD_FORMAT_BANNER : null;
                                                LoadConfigurationInternal loadConfigurationInternal4 = unityAdsLoadOptions17.loadConfiguration;
                                                anonymousClass3.L$0 = androidLoad12;
                                                androidLoad6 = androidLoad12;
                                                try {
                                                    anonymousClass3.L$1 = headerBiddingAdMarkup6;
                                                    anonymousClass3.L$2 = byteString13;
                                                    anonymousClass3.L$3 = str20;
                                                    anonymousClass3.L$4 = unityAdsLoadOptions17;
                                                    anonymousClass3.L$5 = context12;
                                                    anonymousClass3.L$6 = c0Var;
                                                    anonymousClass3.L$7 = diagnosticAdType14;
                                                    anonymousClass3.L$8 = tmpAdObject;
                                                    anonymousClass3.I$0 = z10 ? 1 : 0;
                                                    anonymousClass3.I$1 = i10;
                                                    anonymousClass3.J$0 = jB12;
                                                    anonymousClass3.I$2 = r15;
                                                    anonymousClass3.label = 3;
                                                    try {
                                                        objInvoke2 = getAdPlayerConfigRequest.invoke(str20, byteString13, configurationToken, adFormat, loadConfigurationInternal4, anonymousClass3);
                                                        anonymousClass3 = anonymousClass3;
                                                        if (objInvoke2 == aVar15) {
                                                            return aVar15;
                                                        }
                                                        str5 = str20;
                                                        byteString4 = byteString13;
                                                        diagnosticAdType3 = diagnosticAdType14;
                                                        context4 = context12;
                                                        unityAdsLoadOptions3 = unityAdsLoadOptions17;
                                                        i16 = r15;
                                                        adObject3 = tmpAdObject;
                                                        i15 = z10 ? 1 : 0;
                                                        headerBiddingAdMarkup = headerBiddingAdMarkup6;
                                                        androidLoad3 = androidLoad6;
                                                        r13 = jB12;
                                                        aVar4 = aVar15;
                                                        UniversalRequestOuterClass.UniversalRequest universalRequest4 = (UniversalRequestOuterClass.UniversalRequest) objInvoke2;
                                                        RequestPolicy requestPolicyInvoke4 = androidLoad3.getRequestPolicy.invoke();
                                                        r27 = r13;
                                                        jB = tg.d.b();
                                                        GatewayClient gatewayClient4 = androidLoad3.gatewayClient;
                                                        OperationType operationType4 = OperationType.LOAD_HEADER_BIDDING;
                                                        anonymousClass3.L$0 = androidLoad3;
                                                        anonymousClass3.L$1 = headerBiddingAdMarkup;
                                                        anonymousClass3.L$2 = byteString4;
                                                        anonymousClass3.L$3 = str5;
                                                        anonymousClass3.L$4 = unityAdsLoadOptions3;
                                                        anonymousClass3.L$5 = context4;
                                                        anonymousClass3.L$6 = diagnosticAdType3;
                                                        anonymousClass3.L$7 = adObject3;
                                                        diagnosticAdType7 = diagnosticAdType3;
                                                        anonymousClass3.L$8 = null;
                                                        anonymousClass3.I$0 = i15;
                                                        anonymousClass3.I$1 = i10;
                                                        context5 = context4;
                                                        anonymousClass3.J$0 = r27;
                                                        anonymousClass3.I$2 = i16;
                                                        anonymousClass3.J$1 = jB;
                                                        anonymousClass3.label = 4;
                                                        r28 = r27;
                                                        headerBiddingAdMarkup3 = headerBiddingAdMarkup;
                                                        byteString8 = byteString4;
                                                        str6 = str5;
                                                        unityAdsLoadOptions4 = unityAdsLoadOptions3;
                                                        objRequest$default2 = GatewayClient.DefaultImpls.request$default(gatewayClient4, null, universalRequest4, requestPolicyInvoke4, operationType4, anonymousClass3, 1, null);
                                                        if (objRequest$default2 == aVar4) {
                                                            return aVar4;
                                                        }
                                                        i17 = i16;
                                                        i18 = i10;
                                                        j12 = jB;
                                                        byteString6 = byteString8;
                                                        unityAdsLoadOptions2 = unityAdsLoadOptions4;
                                                        r17 = r28;
                                                        i19 = i15;
                                                        androidLoad5 = androidLoad3;
                                                        headerBiddingAdMarkup2 = headerBiddingAdMarkup3;
                                                        diagnosticAdType4 = diagnosticAdType7;
                                                        aVar6 = aVar4;
                                                        objI = (UniversalResponseOuterClass.UniversalResponse) objRequest$default2;
                                                        String str110 = str6;
                                                        i20 = i17;
                                                        i13 = i18;
                                                        i14 = i19;
                                                        diagnosticAdType5 = diagnosticAdType4;
                                                        str4 = str110;
                                                        r7 = r17;
                                                        aVar8 = aVar6;
                                                        r24 = androidLoad5;
                                                        AdObject adObject17 = adObject3;
                                                        context6 = context5;
                                                        long jB14 = tg.f.b(j12);
                                                        SendDiagnosticEvent sendDiagnosticEvent11 = ((AndroidLoad) r24).sendDiagnosticEvent;
                                                        if (objI instanceof vf.h) {
                                                            str7 = str2;
                                                        } else {
                                                            str7 = str;
                                                        }
                                                        Double d110 = new Double(tg.a.g(jB14, tg.c.MILLISECONDS));
                                                        thB = vf.i.b(objI);
                                                        if (thB != null) {
                                                            errorTokenOrNull = ErrorExtensionsKt.getErrorTokenOrNull(thB);
                                                        } else {
                                                            errorTokenOrNull = null;
                                                        }
                                                        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent11, str7, d110, (Map) null, (Map) null, adObject17, (Integer) null, errorTokenOrNull, (MediationInfo) null, 172, (Object) null);
                                                        n5.y(objI);
                                                        universalResponse = (UniversalResponseOuterClass.UniversalResponse) objI;
                                                        if (universalResponse.hasError()) {
                                                            ErrorOuterClass.PublicErrorCode errorCode7 = universalResponse.getError().getErrorCode();
                                                            m.e(errorCode7, "getErrorCode(...)");
                                                            errorCode = universalResponse.getError().getErrorCode();
                                                            if (errorCode != null) {
                                                                loadErrorMsg = UnityAdsConstants.Messages.MSG_INTERNAL_ERROR;
                                                            } else {
                                                                loadErrorMsg = UnityAdsConstants.Messages.MSG_INTERNAL_ERROR;
                                                            }
                                                            String str111 = loadErrorMsg;
                                                            String errorText6 = universalResponse.getError().getErrorText();
                                                            ErrorOuterClass.Error error11 = universalResponse.getError();
                                                            m.e(error11, "getError(...)");
                                                            i10 = i13;
                                                            r16 = r7;
                                                            failure = new LoadResult.Failure(errorCode7, str111, null, "gateway", errorText6, ErrorExtensionsKt.getErrorTokenOrNull(error11), 4, null);
                                                            r12 = i14;
                                                        } else {
                                                            adPlayerConfigResponse = universalResponse.getPayload().getAdPlayerConfigResponse();
                                                            AdResponseKt.Dsl.Companion companion6 = AdResponseKt.Dsl.Companion;
                                                            AdResponseOuterClass.AdResponse.Builder builderNewBuilder6 = AdResponseOuterClass.AdResponse.newBuilder();
                                                            m.e(builderNewBuilder6, "newBuilder(...)");
                                                            dsl_create = companion6._create(builderNewBuilder6);
                                                            ByteString adData12 = headerBiddingAdMarkup2.getAdData();
                                                            str8 = str10;
                                                            m.e(adData12, str8);
                                                            dsl_create.setAdData(adData12);
                                                            dsl_create.setAdDataVersion(headerBiddingAdMarkup2.getAdDataVersion());
                                                            ByteString trackingToken6 = adPlayerConfigResponse.getTrackingToken();
                                                            m.e(trackingToken6, "getTrackingToken(...)");
                                                            dsl_create.setTrackingToken(trackingToken6);
                                                            ByteString impressionConfiguration6 = adPlayerConfigResponse.getImpressionConfiguration();
                                                            m.e(impressionConfiguration6, "getImpressionConfiguration(...)");
                                                            dsl_create.setImpressionConfiguration(impressionConfiguration6);
                                                            dsl_create.setImpressionConfigurationVersion(adPlayerConfigResponse.getImpressionConfigurationVersion());
                                                            WebviewConfiguration.WebViewConfiguration webviewConfiguration6 = adPlayerConfigResponse.getWebviewConfiguration();
                                                            m.e(webviewConfiguration6, "getWebviewConfiguration(...)");
                                                            dsl_create.setWebviewConfiguration(webviewConfiguration6);
                                                            ByteString adDataRefreshToken6 = adPlayerConfigResponse.getAdDataRefreshToken();
                                                            m.e(adDataRefreshToken6, "getAdDataRefreshToken(...)");
                                                            dsl_create.setAdDataRefreshToken(adDataRefreshToken6);
                                                            CampaignMetadataOuterClass.CampaignMetadata campaignMetadata6 = adPlayerConfigResponse.getCampaignMetadata();
                                                            m.e(campaignMetadata6, "getCampaignMetadata(...)");
                                                            dsl_create.setCampaignMetadata(campaignMetadata6);
                                                            if (adPlayerConfigResponse.hasError()) {
                                                                ErrorOuterClass.Error error12 = adPlayerConfigResponse.getError();
                                                                m.e(error12, "getError(...)");
                                                                dsl_create.setError(error12);
                                                            }
                                                            adData = adPlayerConfigResponse.getAdData();
                                                            m.e(adData, str8);
                                                            if (ByteStringsKt.isNotEmpty(adData)) {
                                                                ByteString adData13 = adPlayerConfigResponse.getAdData();
                                                                m.e(adData13, str8);
                                                                dsl_create.setAdData(adData13);
                                                                dsl_create.setAdDataVersion(adPlayerConfigResponse.getAdDataVersion());
                                                            }
                                                            adResponse_build = dsl_create._build();
                                                            r11 = r7;
                                                            byteString7 = byteString6;
                                                            diagnosticAdType6 = diagnosticAdType5;
                                                            i21 = i14;
                                                            context7 = context6;
                                                            r14 = r24;
                                                            aVar9 = aVar8;
                                                            r22 = i20;
                                                            i22 = i13;
                                                            UnityAdsLoadOptions unityAdsLoadOptions19 = unityAdsLoadOptions2;
                                                            AdResponseOuterClass.AdResponse adResponse11 = adResponse_build;
                                                            HandleGatewayAdResponse handleGatewayAdResponse11 = ((AndroidLoad) r14).handleGatewayAdResponse;
                                                            m.c(adResponse11);
                                                            if (r22 != 0) {
                                                                z8 = z2;
                                                            } else {
                                                                z8 = false;
                                                            }
                                                            anonymousClass3.L$0 = r14;
                                                            anonymousClass3.L$1 = byteString7;
                                                            anonymousClass3.L$2 = null;
                                                            anonymousClass3.L$3 = null;
                                                            anonymousClass3.L$4 = null;
                                                            anonymousClass3.L$5 = null;
                                                            anonymousClass3.L$6 = null;
                                                            anonymousClass3.L$7 = null;
                                                            anonymousClass3.L$8 = null;
                                                            anonymousClass3.I$0 = i21;
                                                            anonymousClass3.I$1 = i22;
                                                            anonymousClass3.J$0 = r11;
                                                            anonymousClass3.label = 5;
                                                            anonymousClass2 = anonymousClass3;
                                                            objInvoke3 = handleGatewayAdResponse11.invoke(unityAdsLoadOptions19, byteString7, adResponse11, context7, str4, diagnosticAdType6, z8, false, anonymousClass2);
                                                            anonymousClass3 = anonymousClass2;
                                                            if (objInvoke3 == aVar9) {
                                                                return aVar9;
                                                            }
                                                            i13 = i22;
                                                            i14 = i21;
                                                            r30 = r14;
                                                            r10 = r11;
                                                            loadResultHandleGatewayException = (LoadResult) objInvoke3;
                                                            if (loadResultHandleGatewayException instanceof LoadResult.Success) {
                                                                ad2 = ((AndroidLoad) r30).adRepository.getAd(byteString7);
                                                                if (ad2 == null) {
                                                                    loadResultHandleGatewayException = new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED, LoadResult.MSG_AD_OBJECT, null, "ad_object_not_found", null, null, 52, null);
                                                                } else {
                                                                    loadResultHandleGatewayException = new LoadResult.Success(ad2);
                                                                }
                                                            } else if (!(loadResultHandleGatewayException instanceof LoadResult.Failure)) {
                                                                throw new bb.m(false);
                                                            }
                                                            r19 = r10;
                                                            failure2 = loadResultHandleGatewayException;
                                                            i10 = i13;
                                                            r20 = i14;
                                                            r110 = r19;
                                                        }
                                                        if (r12 == 0) {
                                                            anonymousClass3.this$0.sessionRepository.setLastLoadLatency((int) com.google.android.recaptcha.internal.a.b(r16));
                                                            if (failure instanceof LoadResult.Success) {
                                                                anonymousClass3.this$0.sessionRepository.incrementSuccessCount();
                                                            } else {
                                                                if (failure instanceof LoadResult.Failure) {
                                                                    throw new bb.m(false);
                                                                }
                                                                anonymousClass3.this$0.sessionRepository.incrementAllErrorsCount();
                                                                if (anonymousClass3.this$0.isCachePhaseFailure((LoadResult.Failure) failure)) {
                                                                    anonymousClass3.this$0.sessionRepository.incrementCacheTimeoutErrorsCount();
                                                                }
                                                            }
                                                        }
                                                        return failure;
                                                    } catch (UnityAdsNetworkException e24) {
                                                        e = e24;
                                                        anonymousClass3 = anonymousClass3;
                                                        i14 = z10 ? 1 : 0;
                                                        i13 = i10;
                                                        r29 = jB12;
                                                        r30 = androidLoad6;
                                                        loadResultHandleGatewayException = r30.handleGatewayException(e);
                                                        r19 = r29;
                                                        failure2 = loadResultHandleGatewayException;
                                                        i10 = i13;
                                                        r20 = i14;
                                                        r110 = r19;
                                                        failure = failure2;
                                                        r12 = r20;
                                                        r16 = r110;
                                                        if (r12 == 0) {
                                                            anonymousClass3.this$0.sessionRepository.setLastLoadLatency((int) com.google.android.recaptcha.internal.a.b(r16));
                                                            if (failure instanceof LoadResult.Success) {
                                                                anonymousClass3.this$0.sessionRepository.incrementSuccessCount();
                                                            } else {
                                                                if (failure instanceof LoadResult.Failure) {
                                                                    throw new bb.m(false);
                                                                }
                                                                anonymousClass3.this$0.sessionRepository.incrementAllErrorsCount();
                                                                if (anonymousClass3.this$0.isCachePhaseFailure((LoadResult.Failure) failure)) {
                                                                    anonymousClass3.this$0.sessionRepository.incrementCacheTimeoutErrorsCount();
                                                                }
                                                            }
                                                        }
                                                        return failure;
                                                    }
                                                } catch (UnityAdsNetworkException e25) {
                                                    e = e25;
                                                }
                                            } catch (UnityAdsNetworkException e26) {
                                                e = e26;
                                                androidLoad6 = androidLoad12;
                                            }
                                        }
                                    } catch (UnityAdsNetworkException e27) {
                                        e = e27;
                                    }
                                } catch (UnityAdsNetworkException e28) {
                                    e = e28;
                                    androidLoad6 = androidLoad12;
                                }
                            } catch (UnityAdsNetworkException e29) {
                                e = e29;
                                androidLoad6 = androidLoad12;
                            }
                        } else {
                            failure2 = new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_LOAD_NOT_INITIALIZED, UnityAdsErrorKt.MSG_BOLD_LOAD_FAIL_SDK_NOT_INITIALIZED, null, "not_initialized", null, null, 52, null);
                            r20 = z10;
                            r110 = jB12;
                        }
                    } catch (UnityAdsNetworkException e30) {
                        e = e30;
                    }
                } catch (UnityAdsNetworkException e31) {
                    e = e31;
                }
            }
            failure = failure2;
            r12 = r20;
            r16 = r110;
            if (r12 == 0) {
                anonymousClass3.this$0.sessionRepository.setLastLoadLatency((int) com.google.android.recaptcha.internal.a.b(r16));
                if (failure instanceof LoadResult.Success) {
                    anonymousClass3.this$0.sessionRepository.incrementSuccessCount();
                } else {
                    if (failure instanceof LoadResult.Failure) {
                        throw new bb.m(false);
                    }
                    anonymousClass3.this$0.sessionRepository.incrementAllErrorsCount();
                    if (anonymousClass3.this$0.isCachePhaseFailure((LoadResult.Failure) failure)) {
                        anonymousClass3.this$0.sessionRepository.incrementCacheTimeoutErrorsCount();
                    }
                }
            }
            return failure;
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((AnonymousClass2) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    public AndroidLoad(y defaultDispatcher, GetAdRequest getAdRequest, GetAdPlayerConfigRequest getAdPlayerConfigRequest, GetRequestPolicy getRequestPolicy, HandleGatewayAdResponse handleGatewayAdResponse, SessionRepository sessionRepository, GatewayClient gatewayClient, AdRepository adRepository, SendDiagnosticEvent sendDiagnosticEvent, ValidateExtrasSize validateExtrasSize) {
        m.f(defaultDispatcher, "defaultDispatcher");
        m.f(getAdRequest, "getAdRequest");
        m.f(getAdPlayerConfigRequest, "getAdPlayerConfigRequest");
        m.f(getRequestPolicy, "getRequestPolicy");
        m.f(handleGatewayAdResponse, "handleGatewayAdResponse");
        m.f(sessionRepository, "sessionRepository");
        m.f(gatewayClient, "gatewayClient");
        m.f(adRepository, "adRepository");
        m.f(sendDiagnosticEvent, "sendDiagnosticEvent");
        m.f(validateExtrasSize, "validateExtrasSize");
        this.defaultDispatcher = defaultDispatcher;
        this.getAdRequest = getAdRequest;
        this.getAdPlayerConfigRequest = getAdPlayerConfigRequest;
        this.getRequestPolicy = getRequestPolicy;
        this.handleGatewayAdResponse = handleGatewayAdResponse;
        this.sessionRepository = sessionRepository;
        this.gatewayClient = gatewayClient;
        this.adRepository = adRepository;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.validateExtrasSize = validateExtrasSize;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AdObject getTmpAdObject(ByteString byteString, String str, boolean z2, DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType, UnityAdsLoadOptions unityAdsLoadOptions) {
        return SendDiagnosticEvent.Companion.getTmpAdObjectForEventSending(byteString, str, z2, unityAdsLoadOptions, diagnosticAdType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LoadResult.Failure handleGatewayException(UnityAdsNetworkException unityAdsNetworkException) {
        ErrorOuterClass.PublicErrorCode errorCode;
        String loadErrorMsg;
        ErrorOuterClass.PublicErrorCode errorCode2;
        boolean z2 = unityAdsNetworkException instanceof NetworkTimeoutException;
        if (z2) {
            errorCode = ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_TIMEOUT;
        } else if (!(unityAdsNetworkException instanceof GatewayException) || (errorCode = ((GatewayException) unityAdsNetworkException).getErrorCode()) == null) {
            errorCode = ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_LOAD_NETWORK;
        }
        ErrorOuterClass.PublicErrorCode publicErrorCode = errorCode;
        if (z2) {
            loadErrorMsg = UnityAdsErrorKt.MSG_BOLD_LOAD_FAIL_TIME_OUT;
        } else if (!(unityAdsNetworkException instanceof GatewayException) || (errorCode2 = ((GatewayException) unityAdsNetworkException).getErrorCode()) == null || (loadErrorMsg = UnityAdsErrorKt.getLoadErrorMsg(errorCode2)) == null) {
            loadErrorMsg = UnityAdsErrorKt.getLoadErrorMsg(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_LOAD_NETWORK);
        }
        return new LoadResult.Failure(publicErrorCode, loadErrorMsg, unityAdsNetworkException, z2 ? "timeout" : "gateway", unityAdsNetworkException.getMessage(), unityAdsNetworkException instanceof GatewayException ? ((GatewayException) unityAdsNetworkException).getErrorToken() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void incrementLoadRequestAdmCount(boolean z2) {
        if (z2) {
            this.sessionRepository.incrementBannerLoadRequestAdmCount();
        } else {
            this.sessionRepository.incrementLoadRequestAdmCount();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void incrementLoadRequestCount(boolean z2) {
        if (z2) {
            this.sessionRepository.incrementBannerLoadRequestCount();
        } else {
            this.sessionRepository.incrementLoadRequestCount();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isCachePhaseFailure(LoadResult.Failure failure) {
        String reason = failure.getReason();
        int iHashCode = reason.hashCode();
        if (iHashCode == -1131560769) {
            return reason.equals("no_webview_entry_point");
        }
        if (iHashCode != -952823001) {
            return iHashCode == -711698443 && reason.equals("adviewer");
        }
        return reason.equals("invalid_url");
    }

    @Override // com.unity3d.ads.core.domain.Load
    public Object invoke(Context context, String str, ByteString byteString, HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup, AdRequestOuterClass.BannerSize bannerSize, UnityAdsLoadOptions unityAdsLoadOptions, ag.c cVar) {
        return e0.P(this.defaultDispatcher, new AnonymousClass2(bannerSize, unityAdsLoadOptions, this, headerBiddingAdMarkup, byteString, str, context, null), cVar);
    }
}
