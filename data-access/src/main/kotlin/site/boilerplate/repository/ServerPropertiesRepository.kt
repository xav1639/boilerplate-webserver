package site.boilerplate.repository

import org.springframework.data.jpa.repository.JpaRepository
import site.boilerplate.entity.ServerProperties

interface ServerPropertiesRepository : JpaRepository<ServerProperties?, Long?>
