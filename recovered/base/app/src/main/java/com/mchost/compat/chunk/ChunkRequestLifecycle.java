package com.mchost.compat.chunk;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX WARN: Classes with same name are omitted, all sources:
  base.apk:mchost-compat/chunk-requests-1201-lithium0114.jar:com/mchost/compat/chunk/ChunkRequestLifecycle.class
  base.apk:mchost-compat/chunk-requests-1201-loader0172.jar:com/mchost/compat/chunk/ChunkRequestLifecycle.class
  base.apk:mchost-compat/chunk-requests-1201.jar:com/mchost/compat/chunk/ChunkRequestLifecycle.class
  base.apk:mchost-compat/chunk-requests-canary-1201.jar:com/mchost/compat/chunk/ChunkRequestLifecycle.class
 */
/* JADX INFO: loaded from: base.apk:mchost-compat/chunk-requests-1201-lithium0114.jar:com/mchost/compat/chunk/ChunkRequestLifecycle.class */
public final class ChunkRequestLifecycle {
    private static final List<WeakReference<TrackedChunkRequests>> managers = new ArrayList();
    private static boolean stopping;

    public static synchronized TrackedChunkRequests create() {
        TrackedChunkRequests trackedChunkRequests = new TrackedChunkRequests();
        if (stopping) {
            trackedChunkRequests.close();
            return trackedChunkRequests;
        }
        Iterator<WeakReference<TrackedChunkRequests>> it = managers.iterator();
        while (it.hasNext()) {
            if (it.next().get() == null) {
                it.remove();
            }
        }
        if (managers.size() >= 1024) {
            throw new IllegalStateException("Chunk manager lifecycle budget exceeded");
        }
        managers.add(new WeakReference<>(trackedChunkRequests));
        return trackedChunkRequests;
    }

    public static void stopping() {
        ArrayList<TrackedChunkRequests> arrayList = new ArrayList();
        synchronized (ChunkRequestLifecycle.class) {
            stopping = true;
            Iterator<WeakReference<TrackedChunkRequests>> it = managers.iterator();
            while (it.hasNext()) {
                TrackedChunkRequests trackedChunkRequests = it.next().get();
                if (trackedChunkRequests != null) {
                    arrayList.add(trackedChunkRequests);
                }
            }
            managers.clear();
        }
        int iPendingCount = 0;
        for (TrackedChunkRequests trackedChunkRequests2 : arrayList) {
            iPendingCount += trackedChunkRequests2.pendingCount();
            trackedChunkRequests2.close();
        }
        System.out.println("[McHost] CHUNK_FUTURE_STOPPING managers=" + arrayList.size() + " pending=" + iPendingCount);
    }
}
