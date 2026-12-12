use horizon_world::registry::{BlockRegistry, BlockTableFile};
fn main() {
    let dir = "/tmp/vanilla/root/.local/horizon-client/1.7.10";
    let (reg, _) = BlockRegistry::from_facts_json_bytes(&std::fs::read(format!("{dir}/facts.json")).unwrap()).unwrap();
    for file in ["cached-collision.nbt", "occlusion.nbt"] {
        let f = BlockTableFile::open(std::path::Path::new(&format!("{dir}/{file}")), &reg).unwrap();
        let table = f.table(&file.split('.').next().unwrap().replace('-', "_")).unwrap();
        println!("{file}: table opened");
        match table.tag().get("shapes") {
            Some(horizon_core::nbt::Tag::List(l)) => println!("  shapes len={}", l.len()),
            Some(o) => println!("  shapes id={}", o.id()),
            None => println!("  shapes MISSING"),
        }
    }
}
