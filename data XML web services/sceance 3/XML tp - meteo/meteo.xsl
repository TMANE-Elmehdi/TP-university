<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="3.0">
    <xsl:template match="/">
        <html>
            <head>
                <title>Meteo</title>
            </head>
            <body>
                <xsl:for-each select="meteo/mesure">
                    <h2>Date : <xsl:value-of select="@date"/></h2>
                    <table border="1" cellpadding="5" cellspacing="0">
                        <tr>
                            <th>VILLE</th>
                            <th>Temperature</th>
                        </tr>
                         <xsl:for-each select="ville">
                             <tr>
                                <td><xsl:value-of select="@nom"/></td>    
                                <td><xsl:value-of select="@temperature"/></td>
                              </tr>
                         </xsl:for-each>
                        
                    </table>
                </xsl:for-each>
            </body>
        </html>
    </xsl:template>
</xsl:stylesheet>