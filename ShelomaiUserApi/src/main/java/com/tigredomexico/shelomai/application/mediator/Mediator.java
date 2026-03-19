package com.tigredomexico.shelomai.application.mediator;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Instance;
import jakarta.inject.Inject;

/**
 * Mediator para tratamento de requests da aplicação.
 */
@ApplicationScoped
public class Mediator {
    @Inject
    Instance<RequestHandler<?, ?>> handlers;

    @SuppressWarnings("unchecked")
    public <TResponse> TResponse send(Request<TResponse> request) {
        for (RequestHandler<?, ?> handler : handlers) {
            if (handlerCanHandle(handler, request)) {
                return ((RequestHandler<Request<TResponse>, TResponse>) handler)
                        .handle(request);
            }
        }
        throw new RuntimeException("Handler not found");
    }

    private boolean handlerCanHandle(RequestHandler<?, ?> handler, Object request) {
        return handler.getClass()
                .getGenericInterfaces()[0]
                .getTypeName()
                .contains(request.getClass().getSimpleName());
    }
}