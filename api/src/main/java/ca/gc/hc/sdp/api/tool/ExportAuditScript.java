package ca.gc.hc.sdp.api.tool;

import java.util.EnumSet;

import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.tool.hbm2ddl.SchemaExport;
import org.hibernate.tool.schema.TargetType;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.orm.hibernate5.LocalSessionFactoryBuilder;

/**
 * a tool to generate Database DDL for entities
 */
public class ExportAuditScript {
	public static void main(String[] args) {
		StandardServiceRegistryBuilder registryBuilder = new StandardServiceRegistryBuilder()
				.applySetting("hibernate.dialect", "org.hibernate.dialect.Oracle12cDialect"); // dialect

		MetadataSources metadataSources = new MetadataSources(registryBuilder.build());

		PathMatchingResourcePatternResolver resourceLoader = new PathMatchingResourcePatternResolver();
		// new LocalSessionFactoryBuilder(null, resourceLoader,
		// metadataSources).scanPackages("ca.gc.hc.sdp.api.entity");
		new LocalSessionFactoryBuilder(null, resourceLoader, metadataSources).scanPackages("ca.gc.hc.sdp.api.entity");

		Metadata metadata = metadataSources.buildMetadata();

		// new SchemaExport().setFormat(true).setOutputFile("audit_ddl.sql")
		// .createOnly(EnumSet.of(TargetType.STDOUT, TargetType.SCRIPT), metadata);
		new SchemaExport().setFormat(true).setOutputFile("audit_ddl.sql")
				.createOnly(EnumSet.of(TargetType.STDOUT, TargetType.SCRIPT), metadata);
	}
}
