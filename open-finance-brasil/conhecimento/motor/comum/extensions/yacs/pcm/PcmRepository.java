package net.openid.conformance.extensions.yacs.pcm;

import org.springframework.data.repository.CrudRepository;

public interface PcmRepository extends CrudRepository<PcmEvent, String> {
}
