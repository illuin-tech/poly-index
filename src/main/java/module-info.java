/**
 * In-memory store with several indexes over the same objects, backed by standard maps or by Lucene.
 *
 * @see tech.illuin.polyindex.IndexedStore
 */
module tech.illuin.polyindex
{
    requires org.apache.lucene.analysis.common;

    requires transitive org.apache.lucene.core;
    requires transitive org.apache.lucene.queryparser;
    requires transitive org.slf4j;

    exports tech.illuin.polyindex;
    exports tech.illuin.polyindex.exception;
    exports tech.illuin.polyindex.key;
    exports tech.illuin.polyindex.operator;
    exports tech.illuin.polyindex.operator.lucene;
    exports tech.illuin.polyindex.operator.lucene.strategy;
    exports tech.illuin.polyindex.operator.map;
    exports tech.illuin.polyindex.operator.map.strategy;
    exports tech.illuin.polyindex.query;
}
