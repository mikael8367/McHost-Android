package io.gitlab.jfronny.libjf.mainhttp.impl.util;

import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: base.apk:mchost-compat/reviewed-mainhttp-317.jar:io/gitlab/jfronny/libjf/mainhttp/impl/util/ClaimPool.class */
public class ClaimPool<T> {
    private final List<ClaimPool<T>.Claim> content = new LinkedList();

    public ClaimPool<T>.Claim claim(T value) {
        return new Claim(value);
    }

    public T getTopmost() {
        if (this.content.isEmpty()) {
            return null;
        }
        return ((Claim) this.content.get(this.content.size() - 1)).value;
    }

    public boolean isEmpty() {
        return this.content.isEmpty();
    }

    /* JADX INFO: loaded from: base.apk:mchost-compat/reviewed-mainhttp-317.jar:io/gitlab/jfronny/libjf/mainhttp/impl/util/ClaimPool$Claim.class */
    public class Claim {
        private final T value;
        private final AtomicBoolean active = new AtomicBoolean(true);

        private Claim(T value) {
            this.value = value;
            ClaimPool.this.content.add(this);
        }

        public void release() {
            if (!this.active.getAndSet(false)) {
                throw new UnsupportedOperationException("Cannot release claim that is already released");
            }
            ClaimPool.this.content.remove(this);
        }
    }
}
