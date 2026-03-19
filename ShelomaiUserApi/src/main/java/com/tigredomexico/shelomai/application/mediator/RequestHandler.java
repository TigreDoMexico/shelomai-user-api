package com.tigredomexico.shelomai.application.mediator;

/**
 * Contrato para handlers de requests da aplicação
 * @param <TRequest> Tipo de requisição
 * @param <TResponse> Tipo de resposta
 */
public interface RequestHandler<TRequest extends Request<TResponse>, TResponse> {
    TResponse handle(TRequest request);
}
