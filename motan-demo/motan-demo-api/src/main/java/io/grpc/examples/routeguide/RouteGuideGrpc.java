package io.grpc.examples.routeguide;

import static io.grpc.stub.ClientCalls.asyncUnaryCall;
import static io.grpc.stub.ClientCalls.asyncServerStreamingCall;
import static io.grpc.stub.ClientCalls.asyncClientStreamingCall;
import static io.grpc.stub.ClientCalls.asyncBidiStreamingCall;
import static io.grpc.stub.ClientCalls.blockingUnaryCall;
import static io.grpc.stub.ClientCalls.blockingServerStreamingCall;
import static io.grpc.stub.ClientCalls.futureUnaryCall;
import static io.grpc.MethodDescriptor.generateFullMethodName;
import static io.grpc.stub.ServerCalls.asyncUnaryCall;
import static io.grpc.stub.ServerCalls.asyncServerStreamingCall;
import static io.grpc.stub.ServerCalls.asyncClientStreamingCall;
import static io.grpc.stub.ServerCalls.asyncBidiStreamingCall;
import static io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall;
import static io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall;

/**
 * <pre>
 * Interface exported by the server.
 * </pre>
 */
@javax.annotation.Generated(value = "by gRPC proto compiler (version 1.0.0)", comments = "Source: route_guide.proto")
public class RouteGuideGrpc {

    private RouteGuideGrpc() {
    }

    public static final String SERVICE_NAME = "routeguide.RouteGuide";

    // Static method descriptors that strictly reflect the proto.
    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
    public static final io.grpc.MethodDescriptor<io.grpc.examples.routeguide.Point, io.grpc.examples.routeguide.Feature> METHOD_GET_FEATURE = io.grpc.MethodDescriptor.create(io.grpc.MethodDescriptor.MethodType.UNARY, generateFullMethodName("routeguide.RouteGuide", "GetFeature"), io.grpc.protobuf.ProtoUtils.marshaller(io.grpc.examples.routeguide.Point.getDefaultInstance()), io.grpc.protobuf.ProtoUtils.marshaller(io.grpc.examples.routeguide.Feature.getDefaultInstance()));

    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
    public static final io.grpc.MethodDescriptor<io.grpc.examples.routeguide.Rectangle, io.grpc.examples.routeguide.Feature> METHOD_LIST_FEATURES = io.grpc.MethodDescriptor.create(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING, generateFullMethodName("routeguide.RouteGuide", "ListFeatures"), io.grpc.protobuf.ProtoUtils.marshaller(io.grpc.examples.routeguide.Rectangle.getDefaultInstance()), io.grpc.protobuf.ProtoUtils.marshaller(io.grpc.examples.routeguide.Feature.getDefaultInstance()));

    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
    public static final io.grpc.MethodDescriptor<io.grpc.examples.routeguide.Point, io.grpc.examples.routeguide.RouteSummary> METHOD_RECORD_ROUTE = io.grpc.MethodDescriptor.create(io.grpc.MethodDescriptor.MethodType.CLIENT_STREAMING, generateFullMethodName("routeguide.RouteGuide", "RecordRoute"), io.grpc.protobuf.ProtoUtils.marshaller(io.grpc.examples.routeguide.Point.getDefaultInstance()), io.grpc.protobuf.ProtoUtils.marshaller(io.grpc.examples.routeguide.RouteSummary.getDefaultInstance()));

    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
    public static final io.grpc.MethodDescriptor<io.grpc.examples.routeguide.RouteNote, io.grpc.examples.routeguide.RouteNote> METHOD_ROUTE_CHAT = io.grpc.MethodDescriptor.create(io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING, generateFullMethodName("routeguide.RouteGuide", "RouteChat"), io.grpc.protobuf.ProtoUtils.marshaller(io.grpc.examples.routeguide.RouteNote.getDefaultInstance()), io.grpc.protobuf.ProtoUtils.marshaller(io.grpc.examples.routeguide.RouteNote.getDefaultInstance()));

    public static RouteGuideStub newStub(io.grpc.Channel channel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RouteGuideBlockingStub newBlockingStub(io.grpc.Channel channel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RouteGuideFutureStub newFutureStub(io.grpc.Channel channel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * <pre>
     * Interface exported by the server.
     * </pre>
     */
    public static abstract class RouteGuideImplBase implements io.grpc.BindableService {

        public void getFeature(io.grpc.examples.routeguide.Point request, io.grpc.stub.StreamObserver<io.grpc.examples.routeguide.Feature> responseObserver) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void listFeatures(io.grpc.examples.routeguide.Rectangle request, io.grpc.stub.StreamObserver<io.grpc.examples.routeguide.Feature> responseObserver) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public io.grpc.stub.StreamObserver<io.grpc.examples.routeguide.Point> recordRoute(io.grpc.stub.StreamObserver<io.grpc.examples.routeguide.RouteSummary> responseObserver) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public io.grpc.stub.StreamObserver<io.grpc.examples.routeguide.RouteNote> routeChat(io.grpc.stub.StreamObserver<io.grpc.examples.routeguide.RouteNote> responseObserver) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @java.lang.Override
        public io.grpc.ServerServiceDefinition bindService() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * <pre>
     * Interface exported by the server.
     * </pre>
     */
    public static final class RouteGuideStub extends io.grpc.stub.AbstractStub<RouteGuideStub> {

        private RouteGuideStub(io.grpc.Channel channel) {
            super(channel);
        }

        private RouteGuideStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
            super(channel, callOptions);
        }

        @java.lang.Override
        protected RouteGuideStub build(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void getFeature(io.grpc.examples.routeguide.Point request, io.grpc.stub.StreamObserver<io.grpc.examples.routeguide.Feature> responseObserver) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void listFeatures(io.grpc.examples.routeguide.Rectangle request, io.grpc.stub.StreamObserver<io.grpc.examples.routeguide.Feature> responseObserver) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public io.grpc.stub.StreamObserver<io.grpc.examples.routeguide.Point> recordRoute(io.grpc.stub.StreamObserver<io.grpc.examples.routeguide.RouteSummary> responseObserver) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public io.grpc.stub.StreamObserver<io.grpc.examples.routeguide.RouteNote> routeChat(io.grpc.stub.StreamObserver<io.grpc.examples.routeguide.RouteNote> responseObserver) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * <pre>
     * Interface exported by the server.
     * </pre>
     */
    public static final class RouteGuideBlockingStub extends io.grpc.stub.AbstractStub<RouteGuideBlockingStub> {

        private RouteGuideBlockingStub(io.grpc.Channel channel) {
            super(channel);
        }

        private RouteGuideBlockingStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
            super(channel, callOptions);
        }

        @java.lang.Override
        protected RouteGuideBlockingStub build(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public io.grpc.examples.routeguide.Feature getFeature(io.grpc.examples.routeguide.Point request) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public java.util.Iterator<io.grpc.examples.routeguide.Feature> listFeatures(io.grpc.examples.routeguide.Rectangle request) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * <pre>
     * Interface exported by the server.
     * </pre>
     */
    public static final class RouteGuideFutureStub extends io.grpc.stub.AbstractStub<RouteGuideFutureStub> {

        private RouteGuideFutureStub(io.grpc.Channel channel) {
            super(channel);
        }

        private RouteGuideFutureStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
            super(channel, callOptions);
        }

        @java.lang.Override
        protected RouteGuideFutureStub build(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public com.google.common.util.concurrent.ListenableFuture<io.grpc.examples.routeguide.Feature> getFeature(io.grpc.examples.routeguide.Point request) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final int METHODID_GET_FEATURE = 0;

    private static final int METHODID_LIST_FEATURES = 1;

    private static final int METHODID_RECORD_ROUTE = 2;

    private static final int METHODID_ROUTE_CHAT = 3;

    private static class MethodHandlers<Req, Resp> implements io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>, io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>, io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>, io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {

        private final RouteGuideImplBase serviceImpl;

        private final int methodId;

        public MethodHandlers(RouteGuideImplBase serviceImpl, int methodId) {
            this.serviceImpl = serviceImpl;
            this.methodId = methodId;
        }

        @java.lang.Override
        @java.lang.SuppressWarnings("unchecked")
        public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @java.lang.Override
        @java.lang.SuppressWarnings("unchecked")
        public io.grpc.stub.StreamObserver<Req> invoke(io.grpc.stub.StreamObserver<Resp> responseObserver) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static io.grpc.ServiceDescriptor getServiceDescriptor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
