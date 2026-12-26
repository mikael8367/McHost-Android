package com.unity3d.ads.core.domain.adload;

import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.adplayer.AndroidWebViewContainer;
import com.unity3d.ads.adplayer.WebViewBridge;
import com.unity3d.ads.adplayer.model.LoadEvent;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WebViewContainerResult {

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class FromPool extends WebViewContainerResult {
        private final AndroidWebViewContainer container;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FromPool(AndroidWebViewContainer container) {
            super(null);
            m.f(container, "container");
            this.container = container;
        }

        public static /* synthetic */ FromPool copy$default(FromPool fromPool, AndroidWebViewContainer androidWebViewContainer, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                androidWebViewContainer = fromPool.container;
            }
            return fromPool.copy(androidWebViewContainer);
        }

        public final AndroidWebViewContainer component1() {
            return this.container;
        }

        public final FromPool copy(AndroidWebViewContainer container) {
            m.f(container, "container");
            return new FromPool(container);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof FromPool) && m.a(this.container, ((FromPool) obj).container);
        }

        @Override // com.unity3d.ads.core.domain.adload.WebViewContainerResult
        public AndroidWebViewContainer getContainer() {
            return this.container;
        }

        public int hashCode() {
            return this.container.hashCode();
        }

        public String toString() {
            return "FromPool(container=" + this.container + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class FullyPreloaded extends WebViewContainerResult {
        private final AdPlayer adPlayer;
        private final WebViewBridge bridge;
        private final AndroidWebViewContainer container;
        private final LoadEvent loadEvent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FullyPreloaded(AndroidWebViewContainer container, AdPlayer adPlayer, WebViewBridge bridge, LoadEvent loadEvent) {
            super(null);
            m.f(container, "container");
            m.f(adPlayer, "adPlayer");
            m.f(bridge, "bridge");
            m.f(loadEvent, "loadEvent");
            this.container = container;
            this.adPlayer = adPlayer;
            this.bridge = bridge;
            this.loadEvent = loadEvent;
        }

        public static /* synthetic */ FullyPreloaded copy$default(FullyPreloaded fullyPreloaded, AndroidWebViewContainer androidWebViewContainer, AdPlayer adPlayer, WebViewBridge webViewBridge, LoadEvent loadEvent, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                androidWebViewContainer = fullyPreloaded.container;
            }
            if ((i4 & 2) != 0) {
                adPlayer = fullyPreloaded.adPlayer;
            }
            if ((i4 & 4) != 0) {
                webViewBridge = fullyPreloaded.bridge;
            }
            if ((i4 & 8) != 0) {
                loadEvent = fullyPreloaded.loadEvent;
            }
            return fullyPreloaded.copy(androidWebViewContainer, adPlayer, webViewBridge, loadEvent);
        }

        public final AndroidWebViewContainer component1() {
            return this.container;
        }

        public final AdPlayer component2() {
            return this.adPlayer;
        }

        public final WebViewBridge component3() {
            return this.bridge;
        }

        public final LoadEvent component4() {
            return this.loadEvent;
        }

        public final FullyPreloaded copy(AndroidWebViewContainer container, AdPlayer adPlayer, WebViewBridge bridge, LoadEvent loadEvent) {
            m.f(container, "container");
            m.f(adPlayer, "adPlayer");
            m.f(bridge, "bridge");
            m.f(loadEvent, "loadEvent");
            return new FullyPreloaded(container, adPlayer, bridge, loadEvent);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FullyPreloaded)) {
                return false;
            }
            FullyPreloaded fullyPreloaded = (FullyPreloaded) obj;
            return m.a(this.container, fullyPreloaded.container) && m.a(this.adPlayer, fullyPreloaded.adPlayer) && m.a(this.bridge, fullyPreloaded.bridge) && m.a(this.loadEvent, fullyPreloaded.loadEvent);
        }

        public final AdPlayer getAdPlayer() {
            return this.adPlayer;
        }

        public final WebViewBridge getBridge() {
            return this.bridge;
        }

        @Override // com.unity3d.ads.core.domain.adload.WebViewContainerResult
        public AndroidWebViewContainer getContainer() {
            return this.container;
        }

        public final LoadEvent getLoadEvent() {
            return this.loadEvent;
        }

        public int hashCode() {
            return this.loadEvent.hashCode() + ((this.bridge.hashCode() + ((this.adPlayer.hashCode() + (this.container.hashCode() * 31)) * 31)) * 31);
        }

        public String toString() {
            return "FullyPreloaded(container=" + this.container + ", adPlayer=" + this.adPlayer + ", bridge=" + this.bridge + ", loadEvent=" + this.loadEvent + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class OnDemand extends WebViewContainerResult {
        private final AndroidWebViewContainer container;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnDemand(AndroidWebViewContainer container) {
            super(null);
            m.f(container, "container");
            this.container = container;
        }

        public static /* synthetic */ OnDemand copy$default(OnDemand onDemand, AndroidWebViewContainer androidWebViewContainer, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                androidWebViewContainer = onDemand.container;
            }
            return onDemand.copy(androidWebViewContainer);
        }

        public final AndroidWebViewContainer component1() {
            return this.container;
        }

        public final OnDemand copy(AndroidWebViewContainer container) {
            m.f(container, "container");
            return new OnDemand(container);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof OnDemand) && m.a(this.container, ((OnDemand) obj).container);
        }

        @Override // com.unity3d.ads.core.domain.adload.WebViewContainerResult
        public AndroidWebViewContainer getContainer() {
            return this.container;
        }

        public int hashCode() {
            return this.container.hashCode();
        }

        public String toString() {
            return "OnDemand(container=" + this.container + ')';
        }
    }

    public /* synthetic */ WebViewContainerResult(g gVar) {
        this();
    }

    public abstract AndroidWebViewContainer getContainer();

    private WebViewContainerResult() {
    }
}
