package io.gitlab.jfronny.libjf.mainhttp.impl;

import io.gitlab.jfronny.libjf.mainhttp.impl.util.Trie;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: base.apk:mchost-compat/reviewed-mainhttp-317.jar:io/gitlab/jfronny/libjf/mainhttp/impl/HttpDecoder.class */
public class HttpDecoder extends ChannelInboundHandlerAdapter {
    private static final Trie<String> METHOD = Trie.of((List<String>) List.of("GET", "HEAD", "POST", "PUT", "PATCH", "DELETE", "OPTIONS", "TRACE", "CONNECT"));

    /* JADX WARN: Code duplicated, block: B:29:0x010f  */
    public void channelRead(@NotNull ChannelHandlerContext ctx, @NotNull Object msg) throws Exception {
        ByteBuf buf = (ByteBuf) msg;
        buf.markReaderIndex();
        boolean passOn = true;
        try {
            try {
                Trie<String> current = METHOD;
                while (buf.isReadable() && current != null && current.content == null) {
                    current = (Trie) current.next.get((char) buf.readByte());
                }
                if (current == null || current.content == null) {
                    if (1 != 0) {
                        buf.resetReaderIndex();
                        ctx.channel().pipeline().remove(this);
                        ctx.fireChannelRead(msg);
                        return;
                    }
                    return;
                }
                passOn = false;
                buf.resetReaderIndex();
                byte[] data = new byte[buf.readableBytes()];
                buf.readBytes(data);
                buf.release();
                ctx.pipeline().firstContext().writeAndFlush(Unpooled.wrappedBuffer(MainHttp.handle(data))).addListener(ChannelFutureListener.CLOSE);
                if (0 != 0) {
                    buf.resetReaderIndex();
                    ctx.channel().pipeline().remove(this);
                    ctx.fireChannelRead(msg);
                    return;
                }
                return;
            } catch (RuntimeException re) {
                MainHttp.LOGGER.error("Could not process HTTP", re);
                if (passOn) {
                    buf.resetReaderIndex();
                    ctx.channel().pipeline().remove(this);
                    ctx.fireChannelRead(msg);
                    return;
                }
                return;
            }
        } catch (Throwable th2) {
            if (passOn) {
                buf.resetReaderIndex();
                ctx.channel().pipeline().remove(this);
                ctx.fireChannelRead(msg);
            }
            throw th2;
        }
        if (passOn) {
            buf.resetReaderIndex();
            ctx.channel().pipeline().remove(this);
            ctx.fireChannelRead(msg);
        }
        throw th2;
    }
}
