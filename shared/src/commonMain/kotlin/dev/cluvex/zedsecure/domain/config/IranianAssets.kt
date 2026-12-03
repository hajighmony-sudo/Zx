package dev.cluvex.zedsecure.domain.config

/**
 * Iranian DNS resolvers and well-known Iranian SNIs used exclusively by
 * Aether Smart 2. Other ZX engines and profiles remain untouched.
 *
 * Supreme tier: expanded Iranian + regional + global cover lists with
 * priority tiers so Smart 2 can adapt to live probe evidence.
 */
object IranianAssets {

    /** Popular Iranian public DNS (IP + optional DoH). */
    data class DnsEntry(
        val name: String,
        val ips: List<String>,
        val doh: String? = null,
        val priority: Int = 50,
        val notes: String = "",
    )

    val IRANIAN_DNS = listOf(
        DnsEntry("Shecan", listOf("178.22.122.100", "185.51.200.2"), "https://free.shecan.ir/dns-query", 8, "anti-filter"),
        DnsEntry("Shecan-Alt", listOf("178.22.122.101", "185.51.200.3"), "https://dns.shecan.ir/dns-query", 12, "backup"),
        DnsEntry("Electro", listOf("10.202.10.10", "10.202.10.11"), null, 18, "local"),
        DnsEntry("Begzar", listOf("172.29.0.100", "172.29.2.100"), null, 28, "local"),
        DnsEntry("Pishgaman", listOf("185.55.225.25", "185.55.226.26"), null, 35, "isp"),
        DnsEntry("Radar Game", listOf("10.202.10.202", "10.202.10.102"), null, 40, "gaming"),
        DnsEntry("403.online", listOf("10.202.10.10", "10.202.10.11"), null, 45, "anti-filter"),
        DnsEntry("Shelter", listOf("94.103.125.157", "94.103.125.158"), null, 48, "public"),
        DnsEntry("Beshkan", listOf("185.105.236.235", "185.105.237.236"), null, 52, "public"),
    )

    /** Global resilient DNS used as secondary / tertiary. */
    val GLOBAL_DNS = listOf(
        DnsEntry("Cloudflare", listOf("1.1.1.1", "1.0.0.1"), "https://cloudflare-dns.com/dns-query", 60),
        DnsEntry("Cloudflare-Family", listOf("1.1.1.3", "1.0.0.3"), "https://family.cloudflare-dns.com/dns-query", 65),
        DnsEntry("Google", listOf("8.8.8.8", "8.8.4.4"), "https://dns.google/dns-query", 70),
        DnsEntry("Quad9", listOf("9.9.9.9", "149.112.112.112"), "https://dns.quad9.net/dns-query", 80),
        DnsEntry("NextDNS", listOf("45.90.28.0", "45.90.30.0"), "https://dns.nextdns.io", 90),
        DnsEntry("AdGuard", listOf("94.140.14.14", "94.140.15.15"), "https://dns.adguard-dns.com/dns-query", 95),
        DnsEntry("OpenDNS", listOf("208.67.222.222", "208.67.220.220"), null, 100),
    )

    /** Well-known Iranian hostnames suitable for SNI / domain-front cover. */
    val IRANIAN_SNIS = listOf(
        "www.digikala.com",
        "cdn.digikala.com",
        "www.snapp.ir",
        "www.divar.ir",
        "www.aparat.com",
        "www.irancell.ir",
        "www.mci.ir",
        "www.telewebion.com",
        "www.sheypoor.com",
        "www.bankmellat.ir",
        "www.shaparak.ir",
        "www.tapsi.ir",
        "www.okala.com",
        "www.torob.com",
        "www.basalam.com",
        "www.zarinpal.com",
        "www.idpay.ir",
        "www.hamrah-mechanic.com",
        "www.filimo.com",
        "www.namava.ir",
        "cafebazaar.ir",
        "my.irancell.ir",
        "shop.irancell.ir",
        "www.asiatech.ir",
        "www.shatel.ir",
    )

    val GLOBAL_COVER_SNIS = listOf(
        "www.cloudflare.com",
        "cdnjs.cloudflare.com",
        "www.microsoft.com",
        "www.apple.com",
        "www.amazon.com",
        "ajax.googleapis.com",
        "fonts.gstatic.com",
        "www.google.com",
        "www.gstatic.com",
        "static.cloudflareinsights.com",
        "www.fastly.com",
        "www.akamai.com",
    )

    /**
     * Returns ordered DNS list: Iranian first when country is IR or preferIran=true,
     * otherwise global first. Always keeps both families for fallback.
     */
    fun orderedDns(preferIran: Boolean): List<DnsEntry> =
        if (preferIran) IRANIAN_DNS.sortedBy { it.priority } + GLOBAL_DNS.sortedBy { it.priority }
        else GLOBAL_DNS.sortedBy { it.priority } + IRANIAN_DNS.sortedBy { it.priority }

    fun orderedSnis(preferIran: Boolean): List<String> =
        if (preferIran) (IRANIAN_SNIS + GLOBAL_COVER_SNIS).distinct()
        else (GLOBAL_COVER_SNIS + IRANIAN_SNIS).distinct()

    /** Top-N Iranian DNS IPs only (for Xray dns.servers / hosts). */
    fun topIranianIps(limit: Int = 8): List<String> =
        IRANIAN_DNS.flatMap { it.ips }.distinct().take(limit)

    /** Best DoH endpoints when preferIran. */
    fun preferredDoh(preferIran: Boolean): List<String> {
        val list = orderedDns(preferIran).mapNotNull { it.doh }.distinct()
        return list.ifEmpty { listOf("https://cloudflare-dns.com/dns-query") }
    }
}
