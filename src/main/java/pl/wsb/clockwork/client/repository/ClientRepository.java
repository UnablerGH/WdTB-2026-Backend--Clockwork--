package pl.wsb.clockwork.client.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.clockwork.client.entity.Client;

/** Dostęp do klientów; metody findAll, findById, save dziedziczy z JpaRepository. */
public interface ClientRepository extends JpaRepository<Client, Long> {
}
