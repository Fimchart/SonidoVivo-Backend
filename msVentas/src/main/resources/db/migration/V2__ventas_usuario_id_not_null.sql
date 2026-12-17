-- ⚠️ Limpia ventas de prueba inconsistentes (la venta 1 no cuadraba con sus detalles)
DELETE FROM detalle_ventas;
DELETE FROM ventas;

-- usuario_id pasa a ser obligatorio
ALTER TABLE ventas MODIFY COLUMN usuario_id BIGINT NOT NULL;

-- Índices para consultas por usuario
CREATE INDEX idx_ventas_usuario_id ON ventas (usuario_id);
CREATE INDEX idx_ventas_usuario_email ON ventas (usuario_email);