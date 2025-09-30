package com.jni;
// FFmpeg版本4.2.2
public class FFmpeg {

    static {
        System.loadLibrary("avcodec");
        System.loadLibrary("avformat");
        System.loadLibrary("swscale");
        System.loadLibrary("avutil");
        System.loadLibrary("avfilter");
        System.loadLibrary("avformat");
        System.loadLibrary("swresample");
        System.loadLibrary("avdevice");
        System.loadLibrary("ffmpeg");
    }

    public static native String run();

    /**
     * 解码mp3为pcm
     * @param src
     * @param out
     */
    public static native void decodeAudio(String src, String out);
}

