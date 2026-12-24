# water-management
Java 17 + Spring Boot 3.3 WAR + JSF/PrimeFaces (JoinFaces) + JPA/Hibernate + MySQL + Spring Security (BCrypt).
Tomcat EXTERNO: mvn clean package -> copiar target/water-management.war para TOMCAT/webapps/
URL: http://localhost:8080/water-management/  Login inicial: admin / admin123 (trocar de imediato)

## Estrutura
entity (+enums, NamedQueries) / repository / service / controller.bean / controller.rest / security
Entities: CompanySettings, Zone, Customer, WaterConnection, Meter, Tariff, MeterReading,
Invoice, InvoiceItem, Payment, PaymentAllocation, UserAccount.
Telas: login, dashboard, about, clientes, ligacoes, contadores, zonas, tarifas,
facturas (+emitir, imprimir), pagamentos (+receber), utilizadores, settings, access-denied.

## Regras (no Service)
- Uma ligacao so tem uma factura por mes/ano (anulada nao conta).
- Leitura actual < anterior e recusada, excepto troca de contador registada
  (checkbox na emissao; leitura anterior passa a 0 e fica gravado em meter_readings.meter_changed).
- Consumo e total calculados no Service: consumo=actual-anterior;
  valor consumo=MAX(consumo,minimo facturavel) x preco; total=soma dos InvoiceItem.
- Saldo da ligacao/cliente = soma das facturas nao pagas, calculado na hora.
- Pagamento distribui automaticamente pelas facturas mais antigas (PaymentAllocation).
- Factura nao se edita: anula-se com motivo obrigatorio e emite-se outra.
- Multa automatica: botao "Aplicar multas 20%" cria linha LATE_FEE uma unica vez
  por factura vencida (percentagem em CompanySettings).

Perfis: ADMIN (tudo + utilizadores/tarifas/settings), OPERATOR, VIEWER.
REST: GET /api/v1/dashboard/summary (HTTP Basic). Swagger: /swagger-ui.html
