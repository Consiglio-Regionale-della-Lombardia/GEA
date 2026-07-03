package com.sourcesense.crl.webscript.download;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Map;

import org.alfresco.model.ContentModel;
import org.alfresco.service.cmr.repository.ContentReader;
import org.alfresco.service.cmr.repository.ContentService;
import org.alfresco.service.cmr.repository.NodeRef;
import org.alfresco.service.cmr.repository.NodeService;
import org.alfresco.service.cmr.repository.StoreRef;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.extensions.webscripts.AbstractWebScript;
import org.springframework.extensions.webscripts.WebScriptException;
import org.springframework.extensions.webscripts.WebScriptRequest;
import org.springframework.extensions.webscripts.WebScriptResponse;

/**
 * Replicates the legacy /alfresco/d/d/{store_type}/{store_id}/{node_id}/{filename}
 * direct download servlet removed in ACS 7.4+.
 *
 * Streams the node's primary content inline with the correct MIME type and
 * Content-Disposition header so that browsers can display or download the file.
 */
public class DirectDownloadWebScript extends AbstractWebScript {

    private static final Log logger = LogFactory.getLog(DirectDownloadWebScript.class);

    private ContentService contentService;
    private NodeService nodeService;

    @Override
    public void execute(WebScriptRequest req, WebScriptResponse res) throws IOException {

        Map<String, String> templateVars = req.getServiceMatch().getTemplateVars();
        String storeType = templateVars.get("store_type");
        String storeId   = templateVars.get("store_id");
        String nodeId    = templateVars.get("node_id");
        String filename  = templateVars.get("filename");

        if (storeType == null || storeId == null || nodeId == null || filename == null) {
            throw new WebScriptException(400, "Missing required path variables: store_type, store_id, node_id, filename");
        }

        NodeRef nodeRef = new NodeRef(new StoreRef(storeType, storeId), nodeId);

        if (!nodeService.exists(nodeRef)) {
            throw new WebScriptException(404, "Node not found: " + nodeRef);
        }

        ContentReader reader = contentService.getReader(nodeRef, ContentModel.PROP_CONTENT);

        if (reader == null || !reader.exists()) {
            throw new WebScriptException(404, "No content found for node: " + nodeRef);
        }

        String mimetype = reader.getMimetype();
        if (mimetype == null || mimetype.isEmpty()) {
            mimetype = "application/octet-stream";
        }

        res.setContentType(mimetype);
        res.setHeader("Content-Length", String.valueOf(reader.getSize()));
        res.setHeader("Content-Disposition", "inline; filename=\"" + filename + "\"");

        OutputStream out = res.getOutputStream();
        try {
            reader.getContent(out);
        } catch (Exception e) {
            logger.error("Error streaming content for node " + nodeRef + ": " + e.getMessage(), e);
            throw new WebScriptException(500, "Error streaming content for node: " + nodeRef, e);
        } finally {
            out.close();
        }
    }

    public ContentService getContentService() {
        return contentService;
    }

    public void setContentService(ContentService contentService) {
        this.contentService = contentService;
    }

    public NodeService getNodeService() {
        return nodeService;
    }

    public void setNodeService(NodeService nodeService) {
        this.nodeService = nodeService;
    }
}
