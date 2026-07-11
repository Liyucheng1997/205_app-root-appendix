package com.tencent.p037mm.sdk.openapi;

/** Stub replacing decompiled WeChat SDK. */
public class WXMediaMessage {
    public interface IMediaObject {}
    public String title;
    public String description;
    public byte[] thumbData;
    public IMediaObject mediaObject;
    public WXMediaMessage() {}
    public WXMediaMessage(IMediaObject obj) { this.mediaObject = obj; }
}
