package com.badlogic.gdx.physics.box2d;

import com.badlogic.gdx.math.Vector2;

/* JADX INFO: loaded from: classes7.dex */
public class ChainShape extends Shape {
    boolean isLooped = false;

    private native void jniCreateChain(long j, float[] fArr, int i);

    private native void jniCreateLoop(long j, float[] fArr, int i);

    private native void jniSetNextVertex(long j, float f, float f2);

    private native void jniSetPrevVertex(long j, float f, float f2);

    private native long newChainShape();

    public ChainShape() {
        this.addr = newChainShape();
    }

    ChainShape(long addr) {
        this.addr = addr;
    }

    @Override // com.badlogic.gdx.physics.box2d.Shape
    public Shape.Type getType() {
        return Shape.Type.Chain;
    }

    public void createLoop(Vector2[] vertices) {
        float[] verts = new float[vertices.length * 2];
        int i = 0;
        int j = 0;
        while (i < vertices.length * 2) {
            verts[i] = vertices[j].x;
            verts[i + 1] = vertices[j].y;
            i += 2;
            j++;
        }
        jniCreateLoop(this.addr, verts, verts.length / 2);
        this.isLooped = true;
    }

    public void createChain(float[] vertices) {
        jniCreateChain(this.addr, vertices, vertices.length / 2);
        this.isLooped = false;
    }

    public void createChain(Vector2[] vertices) {
        float[] verts = new float[vertices.length * 2];
        int i = 0;
        int j = 0;
        while (i < vertices.length * 2) {
            verts[i] = vertices[j].x;
            verts[i + 1] = vertices[j].y;
            i += 2;
            j++;
        }
        createChain(verts);
    }

    public void setPrevVertex(Vector2 prevVertex) {
        setPrevVertex(prevVertex.x, prevVertex.y);
    }

    public void setPrevVertex(float prevVertexX, float prevVertexY) {
        jniSetPrevVertex(this.addr, prevVertexX, prevVertexY);
    }

    public void setNextVertex(Vector2 nextVertex) {
        setNextVertex(nextVertex.x, nextVertex.y);
    }

    public void setNextVertex(float nextVertexX, float nextVertexY) {
        jniSetNextVertex(this.addr, nextVertexX, nextVertexY);
    }

    public boolean isLooped() {
        return this.isLooped;
    }
}
