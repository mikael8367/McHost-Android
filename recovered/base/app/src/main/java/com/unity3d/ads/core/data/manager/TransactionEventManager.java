package com.unity3d.ads.core.data.manager;

import ag.c;
import cf.hj;
import cf.n5;
import cg.e;
import cg.i;
import com.unity3d.ads.core.data.datasource.ByteStringDataSource;
import com.unity3d.ads.core.data.model.exception.TransactionException;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.data.repository.TransactionEventRepository;
import com.unity3d.ads.core.domain.billing.IsBillingClientAvailable;
import com.unity3d.ads.core.domain.billing.ProductDetailsFetcher;
import com.unity3d.ads.core.domain.events.GetTransactionData;
import com.unity3d.ads.core.domain.events.GetTransactionRequest;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.services.store.gpbl.BillingResultResponseCode;
import com.unity3d.services.store.gpbl.bridges.BillingResultBridge;
import com.unity3d.services.store.gpbl.bridges.PurchaseBridge;
import com.unity3d.services.store.gpbl.bridges.billingclient.BillingClientAdapter;
import com.unity3d.services.store.gpbl.listeners.BillingInitializationListener;
import com.unity3d.services.store.gpbl.listeners.PurchasesResponseListener;
import gatewayprotocol.v1.TransactionEventRequestOuterClass;
import java.util.List;
import kotlin.jvm.internal.g;
import ug.c0;
import ug.e0;
import ug.m;
import vf.r;
import xg.h1;
import xg.k;
import xg.q0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class TransactionEventManager {
    public static final String BILLING_SERVICE_UNAVAILABLE = "Billing client is not available";
    public static final Companion Companion = new Companion(null);
    private static final String INAPP = "inapp";
    private static final String SUBS = "subs";
    private final BillingClientAdapter billingClientAdapter;
    private final GetTransactionData getTransactionData;
    private final GetTransactionRequest getTransactionRequest;
    private final ByteStringDataSource iapTransactionStore;
    private final IsBillingClientAvailable isBillingClientAvailable;
    private final Logger logger;
    private final ProductDetailsFetcher productDetailsFetcher;
    private final c0 scope;
    private final SessionRepository sessionRepository;
    private final TransactionEventRepository transactionEventRepository;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(g gVar) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.manager.TransactionEventManager$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.data.manager.TransactionEventManager$invoke$1", f = "TransactionEventManager.kt", l = {162}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements kg.e {
        Object L$0;
        int label;

        public AnonymousClass1(c cVar) {
            super(2, cVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1(TransactionEventManager transactionEventManager, BillingResultBridge billingResultBridge, List list) {
            transactionEventManager.onPurchasesReceived(billingResultBridge, list, TransactionEventRequestOuterClass.TransactionOrigin.TRANSACTION_ORIGIN_HISTORICAL);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$2(TransactionEventManager transactionEventManager, BillingResultBridge billingResultBridge, List list) {
            transactionEventManager.onPurchasesReceived(billingResultBridge, list, TransactionEventRequestOuterClass.TransactionOrigin.TRANSACTION_ORIGIN_HISTORICAL);
        }

        @Override // cg.a
        public final c create(Object obj, c cVar) {
            return TransactionEventManager.this.new AnonymousClass1(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            int i4 = this.label;
            try {
                if (i4 == 0) {
                    n5.y(obj);
                    if (!TransactionEventManager.this.billingClientAdapter.isInitialized()) {
                        final TransactionEventManager transactionEventManager = TransactionEventManager.this;
                        this.L$0 = transactionEventManager;
                        this.label = 1;
                        final m mVar = new m(1, hj.l(this));
                        mVar.s();
                        transactionEventManager.billingClientAdapter.initialize(new BillingInitializationListener() { // from class: com.unity3d.ads.core.data.manager.TransactionEventManager$invoke$1$1$1
                            private final q0 hasBeenResumed = k.c(Boolean.FALSE);

                            private final void tryResume() {
                                h1 h1Var;
                                Object value;
                                Boolean bool;
                                if (mVar.isActive()) {
                                    q0 q0Var = this.hasBeenResumed;
                                    do {
                                        h1Var = (h1) q0Var;
                                        value = h1Var.getValue();
                                        bool = (Boolean) value;
                                        bool.getClass();
                                    } while (!h1Var.i(value, Boolean.TRUE));
                                    if (bool.booleanValue()) {
                                        return;
                                    }
                                    mVar.resumeWith(r.f34459a);
                                }
                            }

                            private final void tryResumeWithException(Exception exc) {
                                h1 h1Var;
                                Object value;
                                Boolean bool;
                                if (mVar.isActive()) {
                                    q0 q0Var = this.hasBeenResumed;
                                    do {
                                        h1Var = (h1) q0Var;
                                        value = h1Var.getValue();
                                        bool = (Boolean) value;
                                        bool.getClass();
                                    } while (!h1Var.i(value, Boolean.TRUE));
                                    if (bool.booleanValue()) {
                                        return;
                                    }
                                    mVar.resumeWith(n5.i(exc));
                                }
                            }

                            public final q0 getHasBeenResumed() {
                                return this.hasBeenResumed;
                            }

                            @Override // com.unity3d.services.store.gpbl.listeners.BillingClientStateListener
                            public void onBillingServiceDisconnected() {
                                tryResumeWithException(new TransactionException("Billing service disconnected"));
                            }

                            @Override // com.unity3d.services.store.gpbl.listeners.BillingClientStateListener
                            public void onBillingSetupFinished(BillingResultBridge billingResult) {
                                kotlin.jvm.internal.m.f(billingResult, "billingResult");
                                if (billingResult.getResponseCode() != BillingResultResponseCode.OK) {
                                    tryResumeWithException(new TransactionException("Billing setup failed"));
                                } else {
                                    tryResume();
                                }
                            }

                            @Override // com.unity3d.services.store.gpbl.listeners.BillingInitializationListener
                            public void onIsAlreadyInitialized() {
                                tryResume();
                            }

                            @Override // com.unity3d.services.store.gpbl.listeners.PurchaseUpdatedResponseListener
                            public void onPurchaseUpdated(BillingResultBridge billingResult, List<? extends PurchaseBridge> list) {
                                kotlin.jvm.internal.m.f(billingResult, "billingResult");
                                transactionEventManager.onPurchasesReceived(billingResult, list, TransactionEventRequestOuterClass.TransactionOrigin.TRANSACTION_ORIGIN_LIVE_UPDATE);
                            }
                        });
                        if (mVar.r() == aVar) {
                            return aVar;
                        }
                    }
                    return r.f34459a;
                }
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
                if (TransactionEventManager.this.sessionRepository.getNativeConfiguration().getFeatureFlags().getShouldSendIapHistory()) {
                    BillingClientAdapter billingClientAdapter = TransactionEventManager.this.billingClientAdapter;
                    final TransactionEventManager transactionEventManager2 = TransactionEventManager.this;
                    final int i10 = 0;
                    billingClientAdapter.queryPurchasesAsync("inapp", new PurchasesResponseListener() { // from class: com.unity3d.ads.core.data.manager.a
                        @Override // com.unity3d.services.store.gpbl.listeners.PurchasesResponseListener
                        public final void onPurchaseResponse(BillingResultBridge billingResultBridge, List list) {
                            switch (i10) {
                                case 0:
                                    TransactionEventManager.AnonymousClass1.invokeSuspend$lambda$1(transactionEventManager2, billingResultBridge, list);
                                    break;
                                default:
                                    TransactionEventManager.AnonymousClass1.invokeSuspend$lambda$2(transactionEventManager2, billingResultBridge, list);
                                    break;
                            }
                        }
                    });
                    BillingClientAdapter billingClientAdapter2 = TransactionEventManager.this.billingClientAdapter;
                    final TransactionEventManager transactionEventManager3 = TransactionEventManager.this;
                    final int i11 = 1;
                    billingClientAdapter2.queryPurchasesAsync("subs", new PurchasesResponseListener() { // from class: com.unity3d.ads.core.data.manager.a
                        @Override // com.unity3d.services.store.gpbl.listeners.PurchasesResponseListener
                        public final void onPurchaseResponse(BillingResultBridge billingResultBridge, List list) {
                            switch (i11) {
                                case 0:
                                    TransactionEventManager.AnonymousClass1.invokeSuspend$lambda$1(transactionEventManager3, billingResultBridge, list);
                                    break;
                                default:
                                    TransactionEventManager.AnonymousClass1.invokeSuspend$lambda$2(transactionEventManager3, billingResultBridge, list);
                                    break;
                            }
                        }
                    });
                }
            } catch (Exception e10) {
                TransactionEventManager.this.logger.trace(TransactionEventManager.BILLING_SERVICE_UNAVAILABLE, e10);
            }
            return r.f34459a;
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, c cVar) {
            return ((AnonymousClass1) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.manager.TransactionEventManager$onPurchasesReceived$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.data.manager.TransactionEventManager$onPurchasesReceived$1", f = "TransactionEventManager.kt", l = {131, 134, 147, 150}, m = "invokeSuspend")
    public static final class C00491 extends i implements kg.e {
        final /* synthetic */ List<PurchaseBridge> $purchases;
        final /* synthetic */ TransactionEventRequestOuterClass.TransactionOrigin $transactionOrigin;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        final /* synthetic */ TransactionEventManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C00491(List<? extends PurchaseBridge> list, TransactionEventManager transactionEventManager, TransactionEventRequestOuterClass.TransactionOrigin transactionOrigin, c cVar) {
            super(2, cVar);
            this.$purchases = list;
            this.this$0 = transactionEventManager;
            this.$transactionOrigin = transactionOrigin;
        }

        @Override // cg.a
        public final c create(Object obj, c cVar) {
            return new C00491(this.$purchases, this.this$0, this.$transactionOrigin, cVar);
        }

        /* JADX WARN: Code duplicated, block: B:113:0x00f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:27:0x00ca  */
        /* JADX WARN: Code duplicated, block: B:29:0x00d2  */
        /* JADX WARN: Code duplicated, block: B:36:0x00f2  */
        /* JADX WARN: Code duplicated, block: B:41:0x010e  */
        /* JADX WARN: Code duplicated, block: B:44:0x0122  */
        /* JADX WARN: Code duplicated, block: B:45:0x0123  */
        /* JADX WARN: Code duplicated, block: B:47:0x0126 A[ADDED_TO_REGION] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x0193 -> B:107:0x0196). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x01b8 -> B:72:0x01bb). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:81:0x01d9 -> B:82:0x01e4). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:84:0x01e9 -> B:75:0x01c8). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // cg.a
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            /*
                Method dump skipped, instruction units count: 612
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.data.manager.TransactionEventManager.C00491.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, c cVar) {
            return ((C00491) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    public TransactionEventManager(c0 scope, BillingClientAdapter billingClientAdapter, GetTransactionData getTransactionData, GetTransactionRequest getTransactionRequest, TransactionEventRepository transactionEventRepository, ByteStringDataSource iapTransactionStore, IsBillingClientAvailable isBillingClientAvailable, SessionRepository sessionRepository, ProductDetailsFetcher productDetailsFetcher, Logger logger) {
        kotlin.jvm.internal.m.f(scope, "scope");
        kotlin.jvm.internal.m.f(getTransactionData, "getTransactionData");
        kotlin.jvm.internal.m.f(getTransactionRequest, "getTransactionRequest");
        kotlin.jvm.internal.m.f(transactionEventRepository, "transactionEventRepository");
        kotlin.jvm.internal.m.f(iapTransactionStore, "iapTransactionStore");
        kotlin.jvm.internal.m.f(isBillingClientAvailable, "isBillingClientAvailable");
        kotlin.jvm.internal.m.f(sessionRepository, "sessionRepository");
        kotlin.jvm.internal.m.f(productDetailsFetcher, "productDetailsFetcher");
        kotlin.jvm.internal.m.f(logger, "logger");
        this.scope = scope;
        this.billingClientAdapter = billingClientAdapter;
        this.getTransactionData = getTransactionData;
        this.getTransactionRequest = getTransactionRequest;
        this.transactionEventRepository = transactionEventRepository;
        this.iapTransactionStore = iapTransactionStore;
        this.isBillingClientAvailable = isBillingClientAvailable;
        this.sessionRepository = sessionRepository;
        this.productDetailsFetcher = productDetailsFetcher;
        this.logger = logger;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPurchasesReceived(BillingResultBridge billingResultBridge, List<? extends PurchaseBridge> list, TransactionEventRequestOuterClass.TransactionOrigin transactionOrigin) {
        if (billingResultBridge.getResponseCode() != BillingResultResponseCode.OK || list == null || list.isEmpty() || this.billingClientAdapter == null) {
            return;
        }
        e0.D(this.scope, null, null, new C00491(list, this, transactionOrigin, null), 3);
    }

    public final void invoke() {
        if (!this.isBillingClientAvailable.invoke() || this.billingClientAdapter == null) {
            Logger.DefaultImpls.trace$default(this.logger, BILLING_SERVICE_UNAVAILABLE, null, 2, null);
        } else {
            e0.D(this.scope, null, null, new AnonymousClass1(null), 3);
        }
    }
}
